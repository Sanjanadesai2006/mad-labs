package com.example.wallpaperlab3;

import android.app.Activity;
import android.app.WallpaperManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;
import java.io.IOException;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends Activity {
    private static final long INTERVAL_MS = 30000L;
    private final int[] wallpapers = {R.drawable.one, R.drawable.two, R.drawable.three,
            R.drawable.four, R.drawable.five};
    private final Random random = new Random();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    private boolean running = false;
    private int lastIndex = -1;
    private TextView status;
    private Button startButton, stopButton;

    private final Runnable changeTask = new Runnable() {
        @Override public void run() {
            if (!running) return;
            int index = random.nextInt(lastIndex < 0 ? wallpapers.length : wallpapers.length - 1);
            if (lastIndex >= 0 && index >= lastIndex) index++;
            lastIndex = index;
            final int resource = wallpapers[index];
            status.setText("Applying wallpaper... Next change in 30 seconds.");
            worker.execute(() -> {
                try {
                    WallpaperManager manager = WallpaperManager.getInstance(getApplicationContext());
                    if (!manager.isWallpaperSupported() || !manager.isSetWallpaperAllowed()) {
                        runOnUiThread(() -> status.setText("Wallpaper changes are not allowed on this device."));
                        return;
                    }
                    manager.setResource(resource);
                    runOnUiThread(() -> {
                        if (running) status.setText("Wallpaper changed! Next change in 30 seconds.");
                    });
                } catch (IOException | SecurityException error) {
                    runOnUiThread(() -> status.setText("Unable to change wallpaper: " + error.getMessage()));
                }
            });
            handler.postDelayed(this, INTERVAL_MS);
        }
    };

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        status = findViewById(R.id.status);
        startButton = findViewById(R.id.btn_click);
        stopButton = findViewById(R.id.btn_stop);
        startButton.setOnClickListener(v -> {
            if (running) return;
            running = true;
            startButton.setEnabled(false);
            stopButton.setEnabled(true);
            handler.post(changeTask); // Change immediately, then every 30 seconds.
        });
        stopButton.setOnClickListener(v -> stopChanging());
    }
    private void stopChanging() {
        running = false;
        handler.removeCallbacks(changeTask);
        startButton.setEnabled(true);
        stopButton.setEnabled(false);
        status.setText("Stopped. Tap the button to start again.");
    }
    @Override protected void onDestroy() {
        stopChanging();
        worker.shutdown();
        super.onDestroy();
    }
}

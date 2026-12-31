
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

    private final int[] wallpapers = {
            R.drawable.one,
            R.drawable.two,
            R.drawable.three,
            R.drawable.four,
            R.drawable.five
    };

    private final Random random = new Random();

    private final Handler handler =
            new Handler(Looper.getMainLooper());

    private final ExecutorService worker =
            Executors.newSingleThreadExecutor();

    private volatile boolean running = false;
    private volatile boolean activityDestroyed = false;

    private int lastIndex = -1;

    private TextView status;
    private Button startButton, stopButton;

    private final Runnable changeTask = new Runnable() {

        @Override
        public void run() {

            if (!running || activityDestroyed) return;

            // Select a random wallpaper different from the previous one.
            int index;

            do {
                index = random.nextInt(wallpapers.length);
            } while (index == lastIndex);

            lastIndex = index;

            final int resource = wallpapers[index];

            status.setText("Applying wallpaper...");

            worker.execute(() -> {

                try {

                    WallpaperManager manager =
                            WallpaperManager.getInstance(
                                    getApplicationContext());

                    if (!manager.isWallpaperSupported()
                            || !manager.isSetWallpaperAllowed()) {

                        runOnUiThread(() -> {
                            if (running && !activityDestroyed) {
                                status.setText(
                                        "Wallpaper changes are not allowed.");
                                stopChanging();
                            }
                        });

                        return;
                    }

                    manager.setResource(resource);

                    runOnUiThread(() -> {
                        if (running && !activityDestroyed) {
                            status.setText(
                                    "Wallpaper changed successfully! " +
                                            "Next change in 30 seconds.");
                        }
                    });

                } catch (IOException | SecurityException error) {

                    runOnUiThread(() -> {
                        if (running && !activityDestroyed) {
                            status.setText(
                                    "Unable to change wallpaper: "
                                            + error.getMessage());
                            stopChanging();
                        }
                    });

                } finally {

                    // Schedule next change after 30 seconds.
                    if (running && !activityDestroyed) {
                        handler.postDelayed(
                                changeTask, INTERVAL_MS);
                    }
                }
            });
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        status = findViewById(R.id.status);
        startButton = findViewById(R.id.btn_click);
        stopButton = findViewById(R.id.btn_stop);

        // Restore previous state if Activity is recreated.
        if (savedInstanceState != null) {

            running = savedInstanceState.getBoolean("running", false);

            lastIndex = savedInstanceState.getInt("lastIndex", -1);
        }

        updateButtons();

        if (running) {
            status.setText("Wallpaper changing is active.");
            handler.postDelayed(changeTask, INTERVAL_MS);
        }

        startButton.setOnClickListener(v -> {

            if (running) return;

            running = true;

            updateButtons();

            status.setText("Starting wallpaper changes...");

            // Change wallpaper immediately.
            handler.post(changeTask);
        });

        stopButton.setOnClickListener(v -> stopChanging());
    }

    private void updateButtons() {

        startButton.setEnabled(!running);
        stopButton.setEnabled(running);
    }

    private void stopChanging() {

        running = false;

        handler.removeCallbacks(changeTask);

        updateButtons();

        status.setText(
                "Stopped. Tap the button to start again.");
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {

        outState.putBoolean("running", running);
        outState.putInt("lastIndex", lastIndex);

        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onDestroy() {

        activityDestroyed = true;
        running = false;

        handler.removeCallbacks(changeTask);

        worker.shutdown();

        super.onDestroy();
    }
}

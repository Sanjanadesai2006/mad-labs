package com.example.counter;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {
    TextView ctr;
    Button start, stop;
    int counter = 0;
    volatile boolean running = false;
    private Thread counterThread;
    private int generation = 0;

    Handler handler = new Handler(Looper.getMainLooper()) {
        @Override public void handleMessage(Message m) {
            if (m.arg1 == generation && running) {
                ctr.setText(String.valueOf(m.what));
            }
        }
    };

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        start = findViewById(R.id.btn_start);
        stop = findViewById(R.id.btn_stop);
        ctr = findViewById(R.id.counter);

        start.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                if (running) return; // Avoid starting multiple threads.
                counter = 0;
                running = true;
                generation++;
                start.setEnabled(false);
                stop.setEnabled(true);
                counterThread = new MyCounter(generation);
                counterThread.start();
            }
        });
        stop.setEnabled(false);
        stop.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                stopCounting();
            }
        });
    }

    private void stopCounting() {
        running = false;
        generation++; // Ignore any pending messages from the old thread.
        if (counterThread != null) counterThread.interrupt();
        start.setEnabled(true);
        stop.setEnabled(false);
    }

    class MyCounter extends Thread {
        private final int runGeneration;
        MyCounter(int runGeneration) { this.runGeneration = runGeneration; }
        @Override public void run() {
            int value = 0;
            while (running && runGeneration == generation && !isInterrupted()) {
                value++;
                Message message = handler.obtainMessage(value);
                message.arg1 = runGeneration;
                handler.sendMessage(message);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {
                    break;
                }
            }
        }
    }

    @Override protected void onDestroy() {
        stopCounting();
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}

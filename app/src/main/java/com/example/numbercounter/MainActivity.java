package com.example.numbercounter;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView textCounter;
    private Button btnStart, btnStop;

    private int counter = 0;
    private boolean isRunning = false;

    private Handler handler = new Handler();
    private Runnable runnable = new Runnable() {
        @Override
        public void run() {
            counter++;
            textCounter.setText(String.valueOf(counter));
            handler.postDelayed(this, 1000); // increase every 1 second
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("COUNTER APPLICATION");
        setContentView(R.layout.activity_main);

        textCounter = findViewById(R.id.textCounter);
        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);
        btnStop.setEnabled(false);


        btnStart.setOnClickListener(v -> startCounter());
        btnStop.setOnClickListener(v -> stopCounter());
    }

    private void startCounter() {
        if (isRunning) return;
        counter = 1;
        textCounter.setText(String.valueOf(counter));
        handler.postDelayed(runnable, 1000);
        isRunning = true;
        btnStart.setEnabled(false);
        btnStop.setEnabled(true);
    }

    private void stopCounter() {
        handler.removeCallbacks(runnable);
        isRunning = false;
        btnStart.setEnabled(true);
        btnStop.setEnabled(false);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(runnable);
        super.onDestroy();
    }
}

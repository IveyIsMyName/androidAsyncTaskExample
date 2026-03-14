package com.example.asyncexample;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView statusTextView;
    private TextView progressTextView;
    private ProgressBar progressBar;
    private Button startButton;
    private Button cancelButton;

    private DownloadAsyncTask downloadAsyncTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        statusTextView = findViewById(R.id.statusTextView);
        progressTextView = findViewById(R.id.progressTextView);
        progressBar = findViewById(R.id.progressBar);
        startButton = findViewById(R.id.startButton);
        cancelButton = findViewById(R.id.cancelButton);

        statusTextView.setText("Pending");

        startButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                startTask();
            }
        });

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                cancelTask();
            }
        });
    }

    private void startTask(){
        // Отключаем кнопку Start, включаем Cancel
        startButton.setEnabled(false);
        cancelButton.setEnabled(true);

        // Создаем и запускаем AsyncTask, передавая все необходимые View
        downloadAsyncTask = new DownloadAsyncTask(
                statusTextView,
                progressTextView,
                progressBar,
                startButton,
                cancelButton
        );
        downloadAsyncTask.execute();
    }

    private void cancelTask(){
        if (downloadAsyncTask != null &&
                downloadAsyncTask.getStatus() == AsyncTask.Status.RUNNING) {
            downloadAsyncTask.cancel(true);
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        // Сохраняем состояние кнопок
        outState.putBoolean("startButtonEnabled", startButton.isEnabled());
        outState.putBoolean("cancelButtonEnabled", cancelButton.isEnabled());
        outState.putString("status", statusTextView.getText().toString());
        outState.putString("progress", progressTextView.getText().toString());
        outState.putInt("progressValue", progressBar.getProgress());
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        // Восстанавливаем состояние UI
        startButton.setEnabled(savedInstanceState.getBoolean("startButtonEnabled"));
        cancelButton.setEnabled(savedInstanceState.getBoolean("cancelButtonEnabled"));
        statusTextView.setText(savedInstanceState.getString("status"));
        progressTextView.setText(savedInstanceState.getString("progress"));
        progressBar.setProgress(savedInstanceState.getInt("progressValue"));
    }
}
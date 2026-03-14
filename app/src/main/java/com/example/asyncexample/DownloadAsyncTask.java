package com.example.asyncexample;

import android.os.AsyncTask;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
@SuppressWarnings("deprecation")

public class DownloadAsyncTask extends AsyncTask<Void, Integer, Void> {
    private TextView statusTextView;
    private TextView progressTextView;
    private ProgressBar progressBar;
    private Button startButton;
    private Button cancelButton;

    private static final int TOTAL_ITERATIONS = 100;
    private static final int DELAY_MS = 300;

    public DownloadAsyncTask(TextView statusTextView, TextView progressTextView, ProgressBar progressBar, Button startButton, Button cancelButton) {
        this.statusTextView = statusTextView;
        this.progressTextView = progressTextView;
        this.progressBar = progressBar;
        this.startButton = startButton;
        this.cancelButton = cancelButton;

        this.progressBar.setMax(TOTAL_ITERATIONS);
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();
        statusTextView.setText("Running");
        progressBar.setProgress(0);
        updateProgressText(0);
    }

    @Override
    protected Void doInBackground(Void... params) {
        for (int i = 1; i <= TOTAL_ITERATIONS; i++) {
            // Проверяем, не была ли задача отменена
            if (isCancelled()) {
                break;
            }

            try {
                // Эмуляция тяжелой задачи
                Thread.sleep(DELAY_MS);
            } catch (InterruptedException e) {
                // Если поток был прерван, выходим из цикла
                break;
            }

            // Публикуем прогресс
            publishProgress(i);
        }
        return null;
    }

    @Override
    protected void onProgressUpdate(Integer... values) {
        super.onProgressUpdate(values);
        int progress = values[0];
        progressBar.setProgress(progress);
        updateProgressText(progress);
    }

    @Override
    protected void onPostExecute(Void aVoid) {
        super.onPostExecute(aVoid);
        // Проверяем, не была ли задача отменена перед завершением
        if (!isCancelled()) {
            // Возвращаем UI в исходное состояние
            startButton.setEnabled(true);
            cancelButton.setEnabled(false);
            statusTextView.setText("Finished");
            progressBar.setProgress(0);
            updateProgressText(0);
        }
    }

    @Override
    protected void onCancelled() {
        super.onCancelled();
        // Обновляем UI при отмене задачи
        statusTextView.setText("Cancelled");
        startButton.setEnabled(true);
        cancelButton.setEnabled(false);
        progressBar.setProgress(0);
        updateProgressText(0);
    }
    // Вспомогательный метод для обновления текста прогресса
    private void updateProgressText(int progress) {
        progressTextView.setText(progress + "/" + TOTAL_ITERATIONS);
    }
}

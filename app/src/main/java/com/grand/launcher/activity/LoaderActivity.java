package com.grand.launcher.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.grand.game.R;
import com.grand.game.core.Config;

import net.lingala.zip4j.core.ZipFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

public class LoaderActivity extends AppCompatActivity {

    private final String path_zip = getExternalFilesDir(null) + "/game.zip";

    ProgressBar progressBar, progressBarInstall;
    TextView textView6, textView7, textview5;

    private boolean started = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_install);
        setTitle("Monta Launcher");

        textview5 = findViewById(R.id.textView5);
        textView7 = findViewById(R.id.textView7);
        textView6 = findViewById(R.id.textView6);
        progressBar = findViewById(R.id.progressBar);
        progressBarInstall = findViewById(R.id.progressBarInstall);

        startDownloadOnce();
    }

    private void startDownloadOnce() {
        if (started) return;
        started = true;
        new Thread(new Runnable() {
            @Override
            public void run() {
                FileOutputStream file = null;
                InputStream in = null;
                try {
                    File dir = getExternalFilesDir(null);
                    if (dir != null && !dir.exists()) dir.mkdirs();
                    File zip = new File(path_zip);
                    file = new FileOutputStream(zip);

                    URLConnection conn = new URL(Config.FILES_URL).openConnection();
                    conn.setConnectTimeout(15000);
                    conn.setReadTimeout(15000);
                    conn.connect();

                    int length = conn.getContentLength();
                    in = conn.getInputStream();

                    byte[] data = new byte[8192];
                    long chet = 0;
                    int read;
                    while ((read = in.read(data)) != -1) {
                        chet += read;
                        file.write(data, 0, read);
                        final long fc = chet;
                        final int fl = length;
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                updateProgress(fc, fl);
                            }
                        });
                    }

                    file.flush();
                    file.close();
                    in.close();

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            textview5.setText("Распаковка файлов игры...");
                            progressBar.setVisibility(View.VISIBLE);
                            progressBarInstall.setVisibility(View.INVISIBLE);
                        }
                    });

                    unzip();

                } catch (Exception e) {
                    Log.e("Downn", "Ошибка " + e);
                    try {
                        if (file != null) file.close();
                        if (in != null) in.close();
                    } catch (Exception ignored) {}
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(LoaderActivity.this, "Ошибка загрузки кэша", Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        }).start();
    }

    private void updateProgress(long downloaded, int total) {
        if (total > 0) {
            long dMb = downloaded / 1048576L;
            long tMb = total / 1048576L;
            int percent = (int) ((downloaded * 100L) / total);
            textView7.setText(dMb + " MB из " + tMb + " MB");
            textView6.setText(percent + "%");
            progressBarInstall.setProgress(percent);
        } else {
            long dMb = downloaded / 1048576L;
            textView7.setText(dMb + " MB");
            textView6.setText("...");
        }
    }

    private void unzip() {
        try {
            new ZipFile(path_zip).extractAll(getExternalFilesDir(null).getAbsolutePath());
            new File(path_zip).delete();

            File marker = new File(getExternalFilesDir(null), ".monta_ready");
            marker.createNewFile();

        } catch (Exception e) {
            e.printStackTrace();
        }
        startActivity(new Intent(this, com.grand.game.core.GTASA.class));
        finish();
    }
}

package com.grand.launcher.activity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.grand.game.R;
import com.grand.game.core.Config;

import net.lingala.zip4j.core.ZipFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

public class LoaderActivity extends AppCompatActivity {

    private final String path_zip =
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/game.zip";

    ProgressBar progressBar, progressBarInstall;
    TextView textView6, textView7, textview5;

    private static final int REQ_STORAGE = 1;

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

        checkAllFilesAccess();
    }

    private void checkAllFilesAccess() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                Toast.makeText(this, "Разрешите доступ ко всем файлам для загрузки кэша", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                intent.setData(Uri.parse("package:" + getPackageName()));
                startActivity(intent);
                return;
            }
        } else if (Build.VERSION.SDK_INT >= 23) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQ_STORAGE);
                return;
            }
        }
        startDownload();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQ_STORAGE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startDownload();
            } else {
                Toast.makeText(this, "Нужно разрешение на запись", Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && Environment.isExternalStorageManager()) {
            startDownload();
        }
    }

    private void startDownload() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                FileOutputStream file = null;
                InputStream in = null;
                try {
                    File zip = new File(path_zip);
                    if (zip.getParentFile() != null && !zip.getParentFile().exists()) {
                        zip.getParentFile().mkdirs();
                    }

                    URLConnection conn = new URL(Config.FILES_URL).openConnection();
                    conn.setConnectTimeout(15000);
                    conn.setReadTimeout(15000);
                    conn.connect();

                    int length = conn.getContentLength();
                    in = conn.getInputStream();
                    file = new FileOutputStream(zip);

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
            new ZipFile(path_zip).extractAll(String.valueOf(Environment.getExternalStorageDirectory()));
            new File(path_zip).delete();

            File marker = new File(Config.GAME_PATH, ".monta_ready");
            if (marker.getParentFile() != null) marker.getParentFile().mkdirs();
            marker.createNewFile();

        } catch (Exception e) {
            e.printStackTrace();
        }
        startActivity(new Intent(this, com.grand.game.core.GTASA.class));
        finish();
    }
}

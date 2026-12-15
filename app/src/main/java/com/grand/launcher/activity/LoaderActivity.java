package com.grand.launcher.activity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.grand.game.R;
import com.grand.game.core.Config;

import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

public class LoaderActivity extends AppCompatActivity {

    private final String path_zip = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) + "/game.zip";
    ProgressBar progressBar, progressBarInstall;
    TextView textView6, textView7, textview5;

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

        requestStoragePermission();
        download(Config.FILES_URL);
    }

    private void requestStoragePermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
            }
        }
    }

    private void download(final String link) {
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
                    file = new FileOutputStream(zip);
                    URLConnection conn = new URL(link).openConnection();
                    conn.connect();
                    int length = conn.getContentLength();
                    in = conn.getInputStream();
                    byte[] data = new byte[4096];
                    int chet = 0, read;
                    while ((read = in.read(data, 0, 4096)) != -1) {
                        chet += read;
                        file.write(data, 0, read);
                        final int fc = chet, fl = length;
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                updateProgress(fc, fl);
                            }
                        });
                    }
                    file.close();
                    in.close();
                } catch (Exception e) {
                    Log.e("Downn", "Ошибка " + e);
                    try {
                        if (file != null) file.close();
                        if (in != null) in.close();
                    } catch (Exception ignored) {
                    }
                }
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        textview5.setText("Распаковка файлов игры...");
                        progressBar.setVisibility(View.VISIBLE);
                        progressBarInstall.setVisibility(View.INVISIBLE);
                    }
                });
                unzip();
            }
        }).start();
    }

    private void updateProgress(int downloaded, int total) {
        int d = downloaded / 1048576, t = total / 1048576;
        textView7.setText(d + " MB из " + t + " MB");
        int p = t > 0 ? (d * 100) / t : 0;
        textView6.setText(p + "%");
        progressBarInstall.setProgress(p);
    }

    private void unzip() {
        try {
            new ZipFile(path_zip).extractAll(String.valueOf(Environment.getExternalStorageDirectory()));
            new File(path_zip).delete();

            // СОЗДАЁМ МАРКЕР, ЧТО КЭШ УСПЕШНО РАСПАКОВАН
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

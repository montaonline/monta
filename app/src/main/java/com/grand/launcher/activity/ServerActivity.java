package com.grand.launcher.activity;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.grand.game.R;
import com.grand.game.core.Config;

import java.io.File;

public class ServerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_server);
        setTitle("Monta Launcher");

        // создаём папку, если её нет
        File dir = new File(Config.GAME_PATH);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        Button play = findViewById(R.id.playbtn);
        ImageView back = findViewById(R.id.select_server_back_button);

        play.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isCacheReady()) {
                    Toast.makeText(ServerActivity.this, "Подключение к MONTA...", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(ServerActivity.this, com.grand.game.core.GTASA.class));
                } else {
                    showCacheMissingDialog();
                }
            }
        });

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ServerActivity.this, MainActivity.class));
            }
        });
    }

    private boolean isCacheReady() {
        File gta = new File(Config.GAME_PATH + "/texdb/gta3.img");
        if (gta.exists()) return true;

        File cinfo = new File(Config.GAME_PATH + "/CINFO.BIN");
        return cinfo.exists();
    }

    private void showCacheMissingDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Кэш игры не найден")
                .setMessage("Скачайте архив с кэшем и распакуйте его в папку:\n\n" +
                        Config.GAME_PATH + "\n\n" +
                        "После распаковки внутри должны быть папки: anim, audio, data, models, SAMP, texdb, Textures, videos и файл CINFO.BIN.\n\n" +
                        "Затем снова нажмите «Играть».")
                .setPositiveButton("Понятно", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                })
                .show();
    }
}

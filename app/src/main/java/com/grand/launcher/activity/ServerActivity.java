package com.grand.launcher.activity;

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

        Button play = findViewById(R.id.playbtn);
        ImageView back = findViewById(R.id.select_server_back_button);

        play.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ServerActivity.this, "Подключение к MONTA...", Toast.LENGTH_SHORT).show();
                if (isCacheReady()) {
                    startActivity(new Intent(ServerActivity.this, com.grand.game.core.GTASA.class));
                } else {
                    startActivity(new Intent(ServerActivity.this, LoaderActivity.class));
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
}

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

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("Monta Launcher");

        Button play = findViewById(R.id.button_play);
        ImageView donate = findViewById(R.id.donate_button);
        Button settings = findViewById(R.id.button_settings);

        play.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ServerActivity.class);
                intent.putExtra("monta_server_ip", Config.SERVER_IP);
                intent.putExtra("monta_server_port", Config.SERVER_PORT);
                intent.putExtra("monta_server_address", Config.SERVER_ADDRESS);
                startActivity(intent);
            }
        });

        donate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Магазин", Toast.LENGTH_SHORT).show();
            }
        });

        settings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Настройки", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

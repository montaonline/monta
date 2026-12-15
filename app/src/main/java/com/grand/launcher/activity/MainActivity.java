package com.grand.launcher.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.grand.game.R;
import com.grand.game.core.Config;

public class MainActivity extends AppCompatActivity {

    public Button playButton;
    public Button settingsButton;
    public ImageView donate_button;
    public ImageButton aboutnickname;
    public EditText nickname;
    public TextView about_nick;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("Monta Launcher");

        playButton = findViewById(R.id.button_play);
        settingsButton = findViewById(R.id.button_settings);
        donate_button = findViewById(R.id.donate_button);
        aboutnickname = findViewById(R.id.ib_info);
        nickname = findViewById(R.id.edittextname);
        about_nick = findViewById(R.id.text_view_info_about_nickname);

        aboutnickname.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Соблюдайте правила MONTA", Toast.LENGTH_SHORT).show();
                about_nick.setVisibility(about_nick.getVisibility() == View.VISIBLE ? View.INVISIBLE : View.VISIBLE);
            }
        });

        settingsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Настройки", Toast.LENGTH_SHORT).show();
            }
        });

        donate_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Магазин", Toast.LENGTH_SHORT).show();
            }
        });

        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nick = nickname.getText().toString().trim();
                if (nick.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Введите ник", Toast.LENGTH_SHORT).show();
                    return;
                }
                Toast.makeText(MainActivity.this, "Запуск MONTA...", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(MainActivity.this, ServerActivity.class);
                intent.putExtra("monta_server_ip", Config.SERVER_IP);
                intent.putExtra("monta_server_port", Config.SERVER_PORT);
                intent.putExtra("monta_server_address", Config.SERVER_ADDRESS);
                startActivity(intent);
            }
        });
    }
}

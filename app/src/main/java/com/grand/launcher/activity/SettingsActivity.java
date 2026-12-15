package com.grand.launcher.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.grand.game.R;
import com.grand.game.core.Config;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        setTitle("Настройки MONTA");

        EditText ipField = findViewById(R.id.settings_ip);
        EditText portField = findViewById(R.id.settings_port);
        EditText nickField = findViewById(R.id.settings_nick);
        Button save = findViewById(R.id.settings_save);
        Button back = findViewById(R.id.settings_back);

        SharedPreferences prefs = getSharedPreferences("monta", MODE_PRIVATE);
        ipField.setText(prefs.getString("ip", Config.SERVER_IP));
        portField.setText(String.valueOf(prefs.getInt("port", Config.SERVER_PORT)));
        nickField.setText(prefs.getString("nick", ""));

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefs.edit()
                        .putString("ip", ipField.getText().toString())
                        .putInt("port", Integer.parseInt(portField.getText().toString()))
                        .putString("nick", nickField.getText().toString())
                        .apply();
                Toast.makeText(SettingsActivity.this, "Сохранено", Toast.LENGTH_SHORT).show();
            }
        });

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}

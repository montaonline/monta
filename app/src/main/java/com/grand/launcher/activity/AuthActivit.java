package com.grand.launcher.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.grand.game.R;

public class AuthActivit extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);
        setTitle("Monta Launcher");

        Button guest = findViewById(R.id.button_guest);
        guest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AuthActivit.this, "Вы успешно вошли!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(AuthActivit.this, MainActivity.class));
            }
        });
    }
}

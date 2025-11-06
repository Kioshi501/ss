package com.example.ss;

import android.os.Bundle;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SingIn extends AppCompatActivity {
    private EditText etLogin, etPassword;
    private Button btnSignIn;

    private final String CORRECT_LOGIN = "wsr";
    private final String CORRECT_PASSWORD = "wsr";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sing_in);

        initViews();
        setupListeners();
    }

    private void initViews() {
        etLogin = findViewById(R.id.etLogin);
        etPassword = findViewById(R.id.etPassword);
        btnSignIn = findViewById(R.id.btnSignIn);
    }

    private void setupListeners() {
        btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String login = etLogin.getText().toString();
                String password = etPassword.getText().toString();

                if (login.equals(CORRECT_LOGIN) && password.equals(CORRECT_PASSWORD)) {
                    Intent intent = new Intent(SingIn.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(SingIn.this,
                            "Неверный логин или пароль", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
package com.example.signupsigninlab5;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Signin extends Activity {
    private int failures = 0;
    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);
        EditText username = findViewById(R.id.username);
        EditText password = findViewById(R.id.password);
        Button login = findViewById(R.id.login);
        String registeredUser = getIntent().getStringExtra("username");
        String registeredPassword = getIntent().getStringExtra("password");
        login.setOnClickListener(v -> {
            String enteredUser = username.getText().toString().trim();
            String enteredPassword = password.getText().toString();
            if (registeredUser != null && registeredPassword != null
                    && registeredUser.equals(enteredUser) && registeredPassword.equals(enteredPassword)) {
                Toast.makeText(this, "Login Successful", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(this, Welcome.class);
                startActivity(intent);
                finish();
            } else {
                failures++;
                Toast.makeText(this, "Login Failed " + failures, Toast.LENGTH_LONG).show();
                if (failures >= 3) {
                    login.setEnabled(false);
                    Toast.makeText(this, "Too many attempts. Please sign up again.", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}

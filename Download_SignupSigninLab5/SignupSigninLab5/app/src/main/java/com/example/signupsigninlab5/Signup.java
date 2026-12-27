package com.example.signupsigninlab5;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

public class Signup extends Activity {
    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText username = findViewById(R.id.username);
        EditText password = findViewById(R.id.password);
        findViewById(R.id.signup).setOnClickListener(v -> {
            String user = username.getText().toString().trim();
            String pass = password.getText().toString();
            if (user.isEmpty()) {
                username.setError("Username cannot be empty");
                Toast.makeText(this, "Username cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!validPassword(pass)) {
                password.setError("At least 8 characters, uppercase, lowercase, number and special character");
                Toast.makeText(this, "Invalid Password", Toast.LENGTH_LONG).show();
                return;
            }
            // Classroom-only demonstration: transfer credentials to the next Activity.
            // Real apps should use secure authentication, not Intent extras for passwords.
            Intent intent = new Intent(this, Signin.class);
            intent.putExtra("username", user);
            intent.putExtra("password", pass);
            startActivity(intent);
        });
    }
    private boolean validPassword(String value) {
        return value.length() >= 8 && value.matches("(?s).*[a-z].*")
                && value.matches("(?s).*[A-Z].*") && value.matches("(?s).*[0-9].*")
                && value.matches("(?s).*[^a-zA-Z0-9\\s].*");
    }
}

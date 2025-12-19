package com.example.myrecipebox.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.*;

import com.example.myrecipebox.R;
import com.example.myrecipebox.db.DBHelper;

public class RegistrationActivity extends AppCompatActivity {
    EditText nameInput, emailInput, passwordInput;
    Button registerBtn;
    TextView loginRedirect;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        dbHelper = new DBHelper(this);
        nameInput = findViewById(R.id.nameInput);
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        registerBtn = findViewById(R.id.registerBtn);
        loginRedirect = findViewById(R.id.loginRedirect);

        // Simplified registration using DBHelper method
        registerBtn.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            String pass = passwordInput.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            dbHelper.insertUser(name, email, pass);
            Toast.makeText(this, "Registered successfully!", Toast.LENGTH_LONG).show();

            // Go back to login screen
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        // Redirect to login page
        loginRedirect.setOnClickListener(v ->
                startActivity(new Intent(this, LoginActivity.class))
        );
    }
}

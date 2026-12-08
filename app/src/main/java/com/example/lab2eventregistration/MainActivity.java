package com.example.lab2eventregistration;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity { //this is public class

    private EditText emailInput;
    private TextView statusLabel;
    private Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        emailInput = findViewById(R.id.emailInput);
        statusLabel = findViewById(R.id.statusLabel);
        registerButton = findViewById(R.id.registerButton);

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailInput.getText().toString().trim();
                if (email.isEmpty()) {
                    statusLabel.setText("Status: Please enter an email.");
                } else {
                    statusLabel.setText("Status: Registered " + email);
                }
            }
        });
    }
}
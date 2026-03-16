package com.example.adnroid_screen_nav;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomeView extends AppCompatActivity {

    String emailStr, passwordStr;
    int age;

    TextView emailText, passwordText, ageText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent intent = getIntent();
        emailStr = intent.getStringExtra("email");
        passwordStr = intent.getStringExtra("password");
        age = intent.getIntExtra("age", 0);

        AlertDialog alertDialog = new AlertDialog.Builder(HomeView.this)
                .setTitle("Login Successful")
                .setMessage("Welcome, " + emailStr + "!")
                .create();
        alertDialog.show();


        emailText = findViewById(R.id.textView3);
        passwordText = findViewById(R.id.textView4);
        ageText = findViewById(R.id.textView5);

        emailText.setText("Email: " + emailStr);
        passwordText.setText("Password: " + passwordStr);
        ageText.setText("Age: " + age);
    }
}
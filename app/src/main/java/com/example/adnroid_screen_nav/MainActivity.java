package com.example.adnroid_screen_nav;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button login;
    EditText email, password;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        email = findViewById(R.id.editTextTextEmailAddress);
        password = findViewById(R.id.editTextTextPassword);

        login = findViewById(R.id.button);
        login.setOnClickListener( v ->{
          String emailstr = email.getText().toString();
          String passwordstr = password.getText().toString();
          if(emailstr.isEmpty()) {
              Toast.makeText(getBaseContext(), "Email is required", Toast.LENGTH_SHORT).show();
              return;
          }

          if(passwordstr.isEmpty()){
                Toast.makeText(getBaseContext(), "Password is required", Toast.LENGTH_SHORT).show();
                return;
          }


            Intent intent = new Intent(MainActivity.this, HomeView.class);
          intent.putExtra("email", emailstr);
          intent.putExtra("password", passwordstr);
          intent.putExtra("age", 22);
            startActivity(intent);
            finish();


        });
    }
}
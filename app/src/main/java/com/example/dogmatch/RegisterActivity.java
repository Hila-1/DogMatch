package com.example.dogmatch;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.firebaseimages.R;

public class RegisterActivity extends AppCompatActivity
{

    private EditText editTextName, editTextEmail, editTextPassword;
    private Button buttonRegister;
    private TextView textLoginHere;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register); // ודא שהשם נכון

        editTextName = findViewById(R.id.editTextName);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonRegister = findViewById(R.id.buttonRegister);
        textLoginHere = findViewById(R.id.textLoginHere);

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                registerUser();
            }
        });

        textLoginHere.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // לדוגמה, נניח שיש LoginActivity
                // Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            //    startActivity(intent);
            }
        });
    }

    private void registerUser() {
        String name = editTextName.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            editTextName.setError("נא להזין שם מלא");
            editTextName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(email)) {
            editTextEmail.setError("נא להזין אימייל");
            editTextEmail.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            editTextPassword.setError("נא להזין סיסמה");
            editTextPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            editTextPassword.setError("הסיסמה חייבת להיות לפחות 6 תווים");
            editTextPassword.requestFocus();
            return;
        }

        Toast.makeText(this, "משתמש נרשם בהצלחה!", Toast.LENGTH_SHORT).show();

        // כאן אפשר להוסיף קוד להוספת המשתמש ל-Database או Firebase
    }
}

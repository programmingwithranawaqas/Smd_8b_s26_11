package com.example.smd_8b_s26_11;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class Signup extends AppCompatActivity {
    Button btnSignup, btnCancel;
    TextView tvLogin;
    TextInputEditText etUsername, etPassword, etCPassword;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();

        btnCancel.setOnClickListener((v)->{
            finish();
        });
        btnSignup.setOnClickListener((v)->{

            String email = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            String cpass = etCPassword.getText().toString().trim();

            if(pass.equals(cpass))
            {
                auth.createUserWithEmailAndPassword(email, pass)
                        .addOnSuccessListener((authResult)->{
                            authResult.getUser().sendEmailVerification();
                            startActivity(new Intent(Signup.this, MainActivity.class));
                            finish();
                        }).addOnFailureListener((e)->{
                            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
                        });
            }

        });

        tvLogin.setOnClickListener((v)->{
            startActivity(new Intent(Signup.this, Login.class));
            finish();
        });
    }

    private void init()
    {
        btnCancel = findViewById(R.id.btnCancel);
        btnSignup = findViewById(R.id.btnSignup);
        tvLogin = findViewById(R.id.tvLogin);
        etPassword = findViewById(R.id.etPassword);
        etCPassword = findViewById(R.id.etCPassword);
        etUsername = findViewById(R.id.etUsername);

        auth = FirebaseAuth.getInstance();

    }
}
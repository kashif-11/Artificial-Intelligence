package com.example.theskill_exchangenetwork;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    // UI elements references mapping
    private EditText editLoginEmail, editLoginPassword;
    private Button btnLoginSubmit;
    private TextView btnRegisterRedirect;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize user login credential form fields
        editLoginEmail = findViewById(R.id.editLoginEmail);
        editLoginPassword = findViewById(R.id.editLoginPassword);
        btnLoginSubmit = findViewById(R.id.btnLoginSubmit);
        btnRegisterRedirect = findViewById(R.id.btnRegisterRedirect);

        // Click interaction router for validating login authentication credentials
        if (btnLoginSubmit != null) {
            btnLoginSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    authenticateUserViaBackend();
                }
            });
        }

        // View interaction router redirecting the user to the registration interface screen
        if (btnRegisterRedirect != null) {
            btnRegisterRedirect.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
                    startActivity(intent);
                }
            });
        }
    }

    /**
     * Captures user login credentials, validates active input parameters,
     * and initializes a secure authentication query pipeline against the online database dataset.
     */
    private void authenticateUserViaBackend() {
        String email = editLoginEmail.getText().toString().trim();
        String password = editLoginPassword.getText().toString().trim();

        // Standard dynamic form empty parameter fallback check
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Build Retrofit transaction client routed straight into global centralized API configuration mapping
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(ApiService.BASE_URL) // Master network gateway interface connection point
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);

        // Map payload data dictionary mapping structures
        HashMap<String, String> payload = new HashMap<>();
        payload.put("email", email);
        payload.put("password", password);

        // Initiate network call stream mapping asynchronously
        apiService.loginUser(payload).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse res = response.body();

                    Toast.makeText(MainActivity.this, "Welcome Back!", Toast.LENGTH_SHORT).show();

                    // Extract user schema data metrics and transfer state arrays over to the dashboard layout interface
                    Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
                    intent.putExtra("user_name", res.getUserName());
                    intent.putExtra("user_email", res.getUserEmail());
                    intent.putExtra("user_skill_have", res.getUserSkillHave());
                    intent.putExtra("user_skill_want", res.getUserSkillWant());
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(MainActivity.this, "Invalid Database Credentials", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Server Connection Failed! Verify your local IP / Cloud Endpoint.", Toast.LENGTH_LONG).show();
            }
        });
    }
}
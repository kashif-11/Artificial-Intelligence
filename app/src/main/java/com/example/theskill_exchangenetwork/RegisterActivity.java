package com.example.theskill_exchangenetwork;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RegisterActivity extends AppCompatActivity {

    // Views configuration references
    private EditText editRegName, editRegEmail, editRegPassword, editRegSkillHave, editRegSkillWant;
    private Button btnRegisterSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize UI component views
        editRegName = findViewById(R.id.editRegName);
        editRegEmail = findViewById(R.id.editRegEmail);
        editRegPassword = findViewById(R.id.editRegPassword);
        editRegSkillHave = findViewById(R.id.editRegSkillHave);
        editRegSkillWant = findViewById(R.id.editRegSkillWant);
        btnRegisterSubmit = findViewById(R.id.btnRegisterSubmit);

        if (btnRegisterSubmit != null) {
            btnRegisterSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    registerNewUserViaBackend();
                }
            });
        }
    }

    /**
     * Extracts input field values, validates data fields,
     * and sends registration credentials to the central database server pipeline.
     */
    private void registerNewUserViaBackend() {
        String name = editRegName.getText().toString().trim();
        String email = editRegEmail.getText().toString().trim();
        String password = editRegPassword.getText().toString().trim();
        String skillHave = editRegSkillHave.getText().toString().trim();
        String skillWant = editRegSkillWant.getText().toString().trim();

        // Basic form fields input validation check
        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || skillHave.isEmpty() || skillWant.isEmpty()) {
            Toast.makeText(this, "Please fill all registration fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Setup Retrofit Engine Instance linked to the central ApiService configuration path
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(ApiService.BASE_URL) // Dynamic global router fallback channel linked here
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);

        // Prepare raw payload data dictionary mappings
        HashMap<String, Object> payload = new HashMap<>();
        payload.put("name", name);
        payload.put("email", email);
        payload.put("password", password);
        payload.put("skill_have", skillHave);
        payload.put("skill_want", skillWant);
        payload.put("bio", "");
        payload.put("portfolio_links", "");
        payload.put("learning_goals", "");

        // Asynchronous Network Pipeline Callback Stream Execution Mapping
        apiService.registerUser(payload).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(RegisterActivity.this, "Account Created Successfully!", Toast.LENGTH_SHORT).show();

                    // Intent routing sequence back to MainActivity login entrance interface
                    Intent intent = new Intent(RegisterActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(RegisterActivity.this, "Registration Failed! Email might already exist.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(RegisterActivity.this, "Server Connection Lost! Verify your local IP / Cloud Endpoint.", Toast.LENGTH_LONG).show();
            }
        });
    }
}
package com.example.theskill_exchangenetwork;

import android.content.Context;
import android.content.SharedPreferences;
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

public class ProfileActivity extends AppCompatActivity {

    // MODIFIED: `127.0.0.1` set kar diya hai taake portfolio update direct ADB reverse bridge ke zariye local Flask server par save ho.
    private static final String BASE_URL = "http://127.0.0.1:5000/";

    private EditText editBio, editLinks, editGoals;
    private Button btnSaveProfile;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        editBio = findViewById(R.id.editBio);
        editLinks = findViewById(R.id.editLinks);
        editGoals = findViewById(R.id.editGoals);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);

        SharedPreferences sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        userEmail = sharedPref.getString("registered_email", null);

        if (btnSaveProfile != null) {
            btnSaveProfile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    savePortfolioDataToServer();
                }
            });
        }
    }

    private void savePortfolioDataToServer() {
        String bio = editBio.getText().toString().trim();
        String links = editLinks.getText().toString().trim();
        String goals = editGoals.getText().toString().trim();

        if (userEmail == null) {
            Toast.makeText(this, "Session error! Please re-login.", Toast.LENGTH_SHORT).show();
            return;
        }

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);

        // Fixed: Use HashMap<String, Object> to match ApiService.updateProfile signature
        HashMap<String, Object> payload = new HashMap<>();
        payload.put("email", userEmail);
        payload.put("bio", bio);
        payload.put("portfolio_links", links);
        payload.put("learning_goals", goals);

        apiService.updateProfile(payload).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(ProfileActivity.this, "Portfolio updated via USB Localhost!", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(ProfileActivity.this, "Failed to connect to Local Server", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
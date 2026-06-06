package com.example.theskill_exchangenetwork;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class DashboardActivity extends AppCompatActivity {

    // MODIFIED: `127.0.0.1` set kar diya hai taake search bar aur recommendations direct ADB reverse port forwarding bridge ko hit karein.
    private static final String BASE_URL = "http://127.0.0.1:5000/";

    private RecyclerView recyclerViewMatches;
    private MatchAdapter matchAdapter;
    private List<MatchModel> matchDataList;
    private EditText searchBarEditText;
    private String currentUserEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView welcomeUserName = findViewById(R.id.welcomeUserName);
        TextView txtSkillHaveLabel = findViewById(R.id.txtSkillHaveLabel);
        TextView txtSkillWantLabel = findViewById(R.id.txtSkillWantLabel);
        searchBarEditText = findViewById(R.id.searchBarEditText);
        recyclerViewMatches = findViewById(R.id.recyclerViewMatches);

        if (recyclerViewMatches != null) {
            recyclerViewMatches.setLayoutManager(new LinearLayoutManager(this));
        }

        matchDataList = new ArrayList<>();
        matchAdapter = new MatchAdapter(matchDataList, this);
        if (recyclerViewMatches != null) {
            recyclerViewMatches.setAdapter(matchAdapter);
        }

        String intentName = getIntent().getStringExtra("user_name");
        currentUserEmail = getIntent().getStringExtra("user_email");
        String intentSkillHave = getIntent().getStringExtra("user_skill_have");
        String intentSkillWant = getIntent().getStringExtra("user_skill_want");

        if (currentUserEmail != null) {
            SharedPreferences sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPref.edit();
            editor.putString("registered_email", currentUserEmail);
            editor.apply();
        }

        if (intentName != null && welcomeUserName != null) welcomeUserName.setText(intentName);
        if (intentSkillHave != null && txtSkillHaveLabel != null) txtSkillHaveLabel.setText(intentSkillHave);
        if (intentSkillWant != null && txtSkillWantLabel != null) txtSkillWantLabel.setText(intentSkillWant);

        if (welcomeUserName != null) {
            welcomeUserName.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent profileIntent = new Intent(DashboardActivity.this, ProfileActivity.class);
                    startActivity(profileIntent);
                }
            });
        }

        if (currentUserEmail != null) {
            fetchAIRecommendations(currentUserEmail);
        }

        if (searchBarEditText != null) {
            searchBarEditText.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    String query = s.toString().trim();
                    if (!query.isEmpty()) {
                        executeLiveSearchFilter(query);
                    } else if (currentUserEmail != null) {
                        fetchAIRecommendations(currentUserEmail);
                    }
                }

                @Override
                public void afterTextChanged(Editable s) {}
            });
        }
    }

    private void fetchAIRecommendations(String email) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);
        apiService.getMatches(email).enqueue(new Callback<List<MatchModel>>() {
            @Override
            public void onResponse(Call<List<MatchModel>> call, Response<List<MatchModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    matchDataList.clear();
                    matchDataList.addAll(response.body());
                    matchAdapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(Call<List<MatchModel>> call, Throwable t) {
                Toast.makeText(DashboardActivity.this, "Network Communication Error", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void executeLiveSearchFilter(String searchKeyword) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);
        apiService.searchSkills(searchKeyword).enqueue(new Callback<List<MatchModel>>() {
            @Override
            public void onResponse(Call<List<MatchModel>> call, Response<List<MatchModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    matchDataList.clear();
                    matchDataList.addAll(response.body());
                    matchAdapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(Call<List<MatchModel>> call, Throwable t) {
                Toast.makeText(DashboardActivity.this, "Search Execution Failure", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
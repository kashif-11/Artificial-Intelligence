package com.example.theskill_exchangenetwork;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ChatActivity extends AppCompatActivity {

    // MODIFIED: `127.0.0.1` set kar diya hai taake chat history load aur send direct ADB reverse bridge ke zariye ho.
    private static final String BASE_URL = "http://127.0.0.1:5000/";

    private RecyclerView recyclerViewChat;
    private ChatAdapter chatAdapter;
    private List<ChatModel> messageList;
    private EditText editChatMessage;
    private Button btnSendChat;

    private String senderEmail;
    private String receiverEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        TextView chatTitle = findViewById(R.id.chatTitle);
        recyclerViewChat = findViewById(R.id.recyclerViewChat);
        editChatMessage = findViewById(R.id.editChatMessage);
        btnSendChat = findViewById(R.id.btnSendChat);

        SharedPreferences sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE);
        senderEmail = sharedPref.getString("registered_email", null);
        receiverEmail = getIntent().getStringExtra("receiver_email");
        String receiverName = getIntent().getStringExtra("receiver_name");

        if (receiverName != null && chatTitle != null) {
            chatTitle.setText("Chat with " + receiverName);
        }

        if (recyclerViewChat != null) {
            recyclerViewChat.setLayoutManager(new LinearLayoutManager(this));
        }

        messageList = new ArrayList<>();
        chatAdapter = new ChatAdapter(messageList, senderEmail);
        if (recyclerViewChat != null) {
            recyclerViewChat.setAdapter(chatAdapter);
        }

        if (btnSendChat != null) {
            btnSendChat.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    sendMessageToServer();
                }
            });
        }

        loadChatHistory();
    }

    private void loadChatHistory() {
        if (senderEmail == null || receiverEmail == null) return;

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);
        apiService.getMessages(senderEmail, receiverEmail).enqueue(new Callback<List<ChatModel>>() {
            @Override
            public void onResponse(Call<List<ChatModel>> call, Response<List<ChatModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    messageList.clear();
                    messageList.addAll(response.body());
                    chatAdapter.notifyDataSetChanged();
                    if (recyclerViewChat != null && messageList.size() > 0) {
                        recyclerViewChat.scrollToPosition(messageList.size() - 1);
                    }
                }
            }

            @Override
            public void onFailure(Call<List<ChatModel>> call, Throwable t) {
                Toast.makeText(ChatActivity.this, "Failed to load messages", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void sendMessageToServer() {
        String messageText = editChatMessage.getText().toString().trim();
        if (messageText.isEmpty()) return;

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);

        HashMap<String, String> payload = new HashMap<>();
        payload.put("sender", senderEmail);
        payload.put("receiver", receiverEmail);
        payload.put("message", messageText);

        apiService.sendMessage(payload).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    editChatMessage.setText("");
                    loadChatHistory();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(ChatActivity.this, "Message transmission error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
package com.example.theskill_exchangenetwork;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatViewHolder> {

    private List<ChatModel> chatMessages;
    private String currentUserEmail;

    public ChatAdapter(List<ChatModel> chatMessages, String currentUserEmail) {
        this.chatMessages = chatMessages;
        this.currentUserEmail = currentUserEmail;
    }

    @NonNull
    @Override
    public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat_message, parent, false);
        return new ChatViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
        ChatModel message = chatMessages.get(position);

        // UI Logic: Check if current user sent this message to show or hide the respective bubbles
        if (message.getSender().equalsIgnoreCase(currentUserEmail)) {
            holder.layoutSender.setVisibility(View.VISIBLE);
            holder.layoutReceiver.setVisibility(View.GONE);
            holder.txtSenderMessage.setText(message.getMessage());
        } else {
            holder.layoutReceiver.setVisibility(View.VISIBLE);
            holder.layoutSender.setVisibility(View.GONE);
            holder.txtReceiverMessage.setText(message.getMessage());
        }
    }

    @Override
    public int getItemCount() {
        return chatMessages.size();
    }

    public static class ChatViewHolder extends RecyclerView.ViewHolder {
        LinearLayout layoutSender, layoutReceiver;
        TextView txtSenderMessage, txtReceiverMessage;

        public ChatViewHolder(@NonNull View itemView) {
            super(itemView);
            layoutSender = itemView.findViewById(R.id.layoutSender);
            layoutReceiver = itemView.findViewById(R.id.layoutReceiver);
            txtSenderMessage = itemView.findViewById(R.id.txtSenderMessage);
            txtReceiverMessage = itemView.findViewById(R.id.txtReceiverMessage);
        }
    }
}
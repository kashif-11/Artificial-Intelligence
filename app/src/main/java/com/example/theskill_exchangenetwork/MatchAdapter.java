package com.example.theskill_exchangenetwork;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.ViewHolder> {

    private List<MatchModel> matchList;
    private Context context;

    // Constructor to pass database list data down into view components
    public MatchAdapter(List<MatchModel> matchList, Context context) {
        this.matchList = matchList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflating the item container structure dynamically
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_match, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final MatchModel match = matchList.get(position);

        // Populating view cards with dynamic values extracted from MongoDB model layers
        holder.nameTxt.setText(match.getName());
        holder.scoreTxt.setText(match.getMatchPercentage());
        holder.detailsTxt.setText("Has: " + match.getSkillHave() + " | Wants: " + match.getSkillWant());

        // Launching the real-time chat activity instance interface when the Propose button is clicked
        holder.btnPropose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent chatIntent = new Intent(context, ChatActivity.class);

                // Passing session context parameters along the Intent bridge stack
                chatIntent.putExtra("receiver_email", match.getEmail());
                chatIntent.putExtra("receiver_name", match.getName());

                context.startActivity(chatIntent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return matchList.size();
    }

    // View Holder design implementation pattern for layout parameter mapping
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nameTxt, scoreTxt, detailsTxt;
        Button btnPropose;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTxt = itemView.findViewById(R.id.matchName);
            scoreTxt = itemView.findViewById(R.id.matchPercentage);
            detailsTxt = itemView.findViewById(R.id.matchSkills);
            btnPropose = itemView.findViewById(R.id.btnPropose);
        }
    }
}
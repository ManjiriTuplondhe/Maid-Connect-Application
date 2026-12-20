package com.example.maidconnect.Adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.maidconnect.AgentList;
import com.example.maidconnect.Model.AgentResponse;
import com.example.maidconnect.R;
import com.example.maidconnect.Utility.Constants;
import com.example.maidconnect.Utility.SessionManager;
import com.example.maidconnect.enquiryform;

import java.util.ArrayList;
import java.util.List;

public class AgentListAdapter extends RecyclerView.Adapter<AgentListAdapter.ViewHolder> {


    private Context mContext;

    private List<AgentResponse> categoryModels = new ArrayList<>();

    public AgentListAdapter(Context mContext, List<AgentResponse> categoryModels) {
        this.mContext = mContext;
        this.categoryModels = categoryModels;
    }

    @NonNull
    @Override
    public AgentListAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.agentlist, viewGroup, false);
        return new AgentListAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AgentListAdapter.ViewHolder holder, final int i) {
        final AgentResponse categoryModel = categoryModels.get(i);


        holder.idtitle.setText("Name : " + categoryModel.getA_name());

        holder.idmo.setText("Mo.: " + categoryModel.getA_mobile());
        holder.idemail.setText("Email: " + categoryModel.getA_email());




        // Email button click listener
        holder.idform.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mContext, enquiryform.class);

                // Pass data using Intent
                intent.putExtra("id", categoryModel.getId());
                intent.putExtra("name", categoryModel.getA_name());
                intent.putExtra("mobile", categoryModel.getA_mobile());
                intent.putExtra("email", categoryModel.getA_email());

                // Check if mContext is not an Activity context
                if (!(mContext instanceof android.app.Activity)) {
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                }

                // Start the next activity
                mContext.startActivity(intent);

            }
        });
    }

    @Override
    public int getItemCount() {
        return categoryModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView idtitle, idmo, idemail;
        Button idform ;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            idtitle = itemView.findViewById(R.id.idtitle);
            idmo = itemView.findViewById(R.id.idmo);
            idemail = itemView.findViewById(R.id.idemail);
            idform = itemView.findViewById(R.id.idform);

        }
    }
}

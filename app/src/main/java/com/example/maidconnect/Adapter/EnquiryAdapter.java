package com.example.maidconnect.Adapter;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.maidconnect.Model.FeedbackResponse;
import com.example.maidconnect.R;

import java.util.ArrayList;
import java.util.List;

public class EnquiryAdapter  extends RecyclerView.Adapter<EnquiryAdapter.ViewHolder>{

    private Context mContext;
    List<FeedbackResponse> categoryModels = new ArrayList<FeedbackResponse>();

    public EnquiryAdapter(Context mContext, List<FeedbackResponse> categoryModels) {
        this.mContext = mContext;
        this.categoryModels = categoryModels;
    }


    @NonNull
    @Override
    public EnquiryAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_feedback_list, viewGroup, false);
        return new EnquiryAdapter.ViewHolder(view);
    }



    @SuppressLint("SetTextI18n")
    @Override
    public void onBindViewHolder(EnquiryAdapter.ViewHolder holder, final int i) {
        final FeedbackResponse categoryModel=categoryModels.get(i);


        holder.idtitle.setText("Name              :- "+categoryModel.getF_name());
        holder.idemail.setText("Email               :- "+categoryModel.getF_email());
        holder.idmo.setText("Mo.No.            :- "+categoryModel.getF_mobile());
        holder.idservice.setText("Service            :- "+categoryModel.getF_services());
        holder.idperson.setText("No.of Person :- "+categoryModel.getNo_of_person());
        holder.idmsg.setText("Message         :- "+categoryModel.getF_emssage());

        holder.call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Get the mobile number
                String mobileNumber = categoryModel.getF_mobile().trim();

                // Create an intent to open the dialer
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + mobileNumber));

                // Fix the Context issue
                if (!(mContext instanceof AppCompatActivity)) {
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                }

                // Start the dialer activity
                mContext.startActivity(intent);
            }
        });
    }


    @Override
    public int getItemCount() {
        return categoryModels.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView idtitle , idemail,idmo,idservice ,idperson,idmsg ;
        Button call;
        ImageView image;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            idtitle=itemView.findViewById(R.id.idtitle);
            idemail=itemView.findViewById(R.id.idemail);
            idmo=itemView.findViewById(R.id.idmo);
            idservice=itemView.findViewById(R.id.idservice);
            idperson=itemView.findViewById(R.id.idperson);
            idmsg=itemView.findViewById(R.id.idmsg);
            call=itemView.findViewById(R.id.call);



        }
    }
}
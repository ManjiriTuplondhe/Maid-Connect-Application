package com.example.maidconnect.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;


import com.example.maidconnect.Model.MaidModel;
import com.example.maidconnect.R;
import com.example.maidconnect.Utility.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class MaidDetailsAdapter extends Adapter<MaidDetailsAdapter.ViewHolder> {
    private Context mContext;
    List<MaidModel> maidModels = new ArrayList<MaidModel>();
    SessionManager sessionManager;

    public MaidDetailsAdapter(Context mContext, List<MaidModel> maidModels, SessionManager sessionManager) {
        this.mContext = mContext;
        this.maidModels = maidModels;
        this.sessionManager = sessionManager;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.profile_list_item, viewGroup, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {

    }

    @Override
    public int getItemCount() {
        return maidModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(View view) {
            super(view);
        }
    }
}

package com.example.maidconnect.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.example.maidconnect.MaidDetailsActivity;
import com.example.maidconnect.Model.MaidModel;
import com.example.maidconnect.R;
import com.example.maidconnect.Utility.SessionManager;

import java.util.ArrayList;
import java.util.List;

public class MaidListAdapter extends RecyclerView.Adapter<MaidListAdapter.ViewHolder> {
    private Context mContext;
    List<MaidModel> maidModels = new ArrayList<MaidModel>();
    SessionManager sessionManager;

    public MaidListAdapter(Context mContext, List<MaidModel> maidModels, SessionManager sessionManager) {
        this.mContext = mContext;
        this.maidModels = maidModels;
        this.sessionManager = sessionManager;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.maid_list_item, viewGroup, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder( ViewHolder viewHolder, int i) {
        final MaidModel maidModel = maidModels.get(i);

        viewHolder.tv_maid_pkid.setText(maidModel.getPkid());
        viewHolder.tv_maid_name.setText(maidModel.getName());
        viewHolder.tv_call.setText(maidModel.getAddress());

        viewHolder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String pkid=maidModel.getPkid();
                String name=maidModel.getName();
                String call=maidModel.getNumber();
                String address=maidModel.getAddress();
                String desc=maidModel.getDesc();
                String maidtype=maidModel.getMaidtype();
                String gender=maidModel.getGender();

                Intent in=new Intent(mContext, MaidDetailsActivity.class);
                in.putExtra("pk_id",pkid);
                in.putExtra("name",name);
                in.putExtra("number",call);
                in.putExtra("address",address);
                in.putExtra("desc",desc);
                in.putExtra("maidtype",maidtype);
                in.putExtra("gender",gender);
                in.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                mContext.startActivity(in);

            }
        });

    }

    @Override
    public int getItemCount() {
        return maidModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tv_maid_name,tv_call,tv_maid_pkid;
        public ViewHolder(View view) {
            super(view);

            tv_maid_name=view.findViewById(R.id.tv_maid_name);
            tv_maid_pkid=view.findViewById(R.id.tv_maid_pkid);
            tv_call=view.findViewById(R.id.tv_call);
        }
    }
}

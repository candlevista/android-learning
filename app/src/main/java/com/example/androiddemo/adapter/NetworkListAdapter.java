package com.example.androiddemo.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androiddemo.R;
import com.example.androiddemo.entity.NetworkListEntity;
import com.google.android.flexbox.FlexboxLayout;

import java.util.List;

public class NetworkListAdapter extends RecyclerView.Adapter<NetworkListAdapter.ViewHolder> {

    private List<NetworkListEntity> mDatas;
    private Context mContext;

    public NetworkListAdapter(Context context) {
        super();
        mContext = context;
    }

    public void setDatas(List<NetworkListEntity> datas) {
        this.mDatas = datas;
    }

    @NonNull
    @Override
    public NetworkListAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.item_network_list, parent, false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull NetworkListAdapter.ViewHolder holder, int position) {
        NetworkListEntity entity = mDatas.get(position);
        holder.setEntity(entity);
    }

    @Override
    public int getItemCount() {
        return mDatas.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView houseImgV;
        TextView titleV;
        LinearLayout tagLayout;
        TextView infoV;
        TextView salePriceV;
        TextView rentPriceV;
        FlexboxLayout featureLayout;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            houseImgV = itemView.findViewById(R.id.iv_house_img);
            titleV = itemView.findViewById(R.id.tv_title);
            tagLayout = itemView.findViewById(R.id.ll_tags);
            infoV = itemView.findViewById(R.id.tv_info);
            salePriceV = itemView.findViewById(R.id.tv_sale_price);
            rentPriceV = itemView.findViewById(R.id.tv_rent_price);
            featureLayout = itemView.findViewById(R.id.fl_feature);
        }

        public void setEntity(NetworkListEntity entity) {

        }
    }
}

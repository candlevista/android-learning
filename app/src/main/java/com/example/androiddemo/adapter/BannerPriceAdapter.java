package com.example.androiddemo.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androiddemo.R;

import java.util.ArrayList;
import java.util.List;

public class BannerPriceAdapter extends RecyclerView.Adapter<BannerPriceAdapter.ViewHolder> {

    private String[] data = {"<300", "300-500", "500-700", "700-1000", "1000-1200", "1200-1500"};
    private int selectedIndex = -1;
    private Context mContext;

    public BannerPriceAdapter(Context context) {
        super();
        mContext = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_house_price, parent, false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String model = data[position];
        holder.textView.setText(model);
        if (selectedIndex == position) {
            holder.textView.setBackground(ResourcesCompat.getDrawable(mContext.getResources(), R.drawable.bg_house_price_sel, null));
            holder.textView.setTextColor(mContext.getResources().getColor(R.color.white, null));
        } else {
            holder.textView.setBackground(ResourcesCompat.getDrawable(mContext.getResources(), R.drawable.bg_house_price, null));
            holder.textView.setTextColor(mContext.getResources().getColor(R.color.title666, null));
        }
        holder.textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedIndex = holder.getAdapterPosition();
                notifyDataSetChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        return data.length;
    }

    static public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView textView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.tv_title);
        }
    }
}

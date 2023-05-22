package com.example.androiddemo.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androiddemo.R;

import java.util.List;

public class SecondTableAdapter extends RecyclerView.Adapter<SecondTableAdapter.SecondViewHolder> {

    private List<String> mDatas;

    private ItemClickListener mClickListener;

    public SecondTableAdapter(List<String> datas, ItemClickListener clickListener) {
        this.mDatas = datas;
        this.mClickListener = clickListener;
    }

    @NonNull
    @Override
    public SecondViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View cell = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_second, parent, false);
        SecondViewHolder holder = new SecondViewHolder(cell, mClickListener);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull SecondViewHolder holder, int position) {
        String title = mDatas.get(position);
        holder.titleV.setText(title);
    }

    @Override
    public int getItemCount() {
        return mDatas.size();
    }

    public interface ItemClickListener {
        void onClickItem(View view, int position);
    }

    static class SecondViewHolder extends RecyclerView.ViewHolder {

        private TextView titleV;

        public SecondViewHolder(@NonNull View itemView, ItemClickListener clickListener) {
            super(itemView);
            titleV = itemView.findViewById(R.id.tv_title);
            titleV.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        clickListener.onClickItem(v, position);
                    }
                }
            });
        }
    }
}

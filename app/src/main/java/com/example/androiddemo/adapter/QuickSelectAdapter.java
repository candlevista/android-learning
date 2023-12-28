package com.example.androiddemo.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androiddemo.R;

public class QuickSelectAdapter extends RecyclerView.Adapter<QuickSelectAdapter.ViewHolder> {

    private Context mContext;

    private String[] data = {"低于参考价", "与参考价相近", "业主急卖", "满五唯一", "满五唯一", "满五唯一"};

    private int selectedIndex = -1;

    public QuickSelectAdapter(Context context) {
        super();
        mContext = context;
    }

    @NonNull
    @Override
    public QuickSelectAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quick_select, parent, false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String model = data[position];
        holder.btn.setText(model);
        holder.btn.setSelected(position == selectedIndex);
        holder.btn.setOnClickListener(new View.OnClickListener() {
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

    static class ViewHolder extends RecyclerView.ViewHolder {

        private TextView btn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            btn = itemView.findViewById(R.id.btn_item);
        }
    }
}

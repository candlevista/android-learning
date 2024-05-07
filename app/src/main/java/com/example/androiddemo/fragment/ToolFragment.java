package com.example.androiddemo.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.launcher.ARouter;
import com.example.androiddemo.R;
import com.example.androiddemo.adapter.ToolAdapter;
import com.example.androiddemo.constant.PathConstant;

public class ToolFragment extends Fragment {

    private ConstraintLayout rootView;

    private RecyclerView rv_main;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return rootView;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        rootView = (ConstraintLayout) View.inflate(getContext(), R.layout.fragment_tool, null);
        initView();
    }

    private void initView() {
        rv_main = rootView.findViewById(R.id.rv_main);

        ToolAdapter adapter = new ToolAdapter(getContext(), new ToolAdapter.ItemClickListener() {
            @Override
            public void onClickItem(String name, int position) {
                switch (name) {
                    case "串口":
                    {
                        ARouter.getInstance().build(PathConstant.SERIAL).navigation();
                    }
                        break;
                    case "蓝牙":
                    {
                        ARouter.getInstance().build(PathConstant.BLUETOOTH).navigation();
                    }
                        break;
                    default:
                        break;
                }
            }
        });
        rv_main.setAdapter(adapter);
        rv_main.setHasFixedSize(true);
        LinearLayoutManager manager = new LinearLayoutManager(getContext());
        manager.setOrientation(LinearLayoutManager.VERTICAL);//默认
        rv_main.setLayoutManager(manager);
    }
}

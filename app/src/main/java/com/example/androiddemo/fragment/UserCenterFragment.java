package com.example.androiddemo.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;

import com.alibaba.android.arouter.launcher.ARouter;
import com.example.androiddemo.R;
import com.example.androiddemo.constant.PathConstant;

public class UserCenterFragment extends Fragment implements View.OnClickListener {
    NestedScrollView rootView;

    ImageView mLoginV;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return rootView;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        rootView = (NestedScrollView) View.inflate(getContext(), R.layout.fragment_user_center, null);
        initSubviews();
    }

    private void initSubviews() {
        mLoginV = rootView.findViewById(R.id.iv_user_unlogin);
        mLoginV.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_user_unlogin: {
                ARouter.getInstance().build(PathConstant.SECOND).navigation();
                break;
            }
            default:
                break;
        }
    }
}

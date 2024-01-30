package com.example.androiddemo.activity;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

import com.example.androiddemo.R;
import com.example.androiddemo.fragment.FormFragment;
import com.example.androiddemo.fragment.HouseListFragment;

public class MainActivity extends AppCompatActivity {

    FrameLayout mMainContent;

    LinearLayout mFooterContent;

    HouseListFragment mHouseListFragment;

    FormFragment mFormFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mMainContent = findViewById(R.id.fl_content);
        mFooterContent = findViewById(R.id.ll_bottom_container);
    }

    /**
     * 隐藏其他不需要显示的Fragment
     */
    public void hintFragment(FragmentTransaction transaction) {
        if (transaction != null) {
            if (mHouseListFragment != null) {
                transaction.hide(mHouseListFragment);
            }
            if (mFormFragment != null) {
                transaction.hide(mFormFragment);
            }
        }
    }

    private void changeIndex(Integer index) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        hintFragment(transaction);
        switch (index) {
            case 0:
            {
                if (mHouseListFragment == null) {
                    mHouseListFragment = new HouseListFragment();
                    transaction.add(R.id.fl_content, mHouseListFragment);
                }
                transaction.show(mHouseListFragment);
            }
                break;
            case 1:
            {
                if (mFormFragment == null) {
                    mFormFragment = new FormFragment();
                    transaction.add(R.id.fl_content, mFormFragment);
                }
                transaction.show(mFormFragment);
            }
            break;
            default:
                break;
        }
        transaction.commitAllowingStateLoss();// 提交更改
    }
}
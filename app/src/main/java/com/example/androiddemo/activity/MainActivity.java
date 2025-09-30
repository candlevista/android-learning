package com.example.androiddemo.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

import com.example.androiddemo.R;
import com.example.androiddemo.fragment.FormFragment;
import com.example.androiddemo.fragment.HouseListFragment;
import com.example.androiddemo.fragment.ToolFragment;
import com.example.androiddemo.fragment.UserCenterFragment;
import com.example.androiddemo.view.FootButtonView;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    FrameLayout mMainContent;

    LinearLayout mFooterContent;

    HouseListFragment mHouseListFragment;

    FormFragment mFormFragment;

    UserCenterFragment mUserFragment;

    ToolFragment mToolFragment;

    FootButtonView mHouseListFoot;

    FootButtonView mFormFoot;

    FootButtonView mUserFoot;

    FootButtonView mTool;

    Integer selecedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mMainContent = findViewById(R.id.fl_content);
        mFooterContent = findViewById(R.id.ll_bottom_container);
        mHouseListFoot = findViewById(R.id.fbv_list);
        mHouseListFoot.setOnClickListener(this);
        mFormFoot = findViewById(R.id.fbv_form);
        mFormFoot.setOnClickListener(this);
        mUserFoot = findViewById(R.id.fbv_user);
        mUserFoot.setOnClickListener(this);
        mTool = findViewById(R.id.fbv_tool);
        mTool.setOnClickListener(this);

        changeIndex(0);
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
            if (mUserFragment != null) {
                transaction.hide(mUserFragment);
            }
            if (mToolFragment != null) {
                transaction.hide(mToolFragment);
            }
        }
    }

    private void changeIndex(Integer index) {
        if (selecedIndex == index) return;
        selecedIndex = index;
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        hintFragment(transaction);
        switch (index) {
            case 0: {
                if (mHouseListFragment == null) {
                    mHouseListFragment = new HouseListFragment();
                    transaction.add(R.id.fl_content, mHouseListFragment);
                }
                transaction.show(mHouseListFragment);
                mHouseListFoot.setChecked(true);
                mFormFoot.setChecked(false);
                mUserFoot.setChecked(false);
                mTool.setChecked(false);
            }
            break;
            case 1: {
                if (mFormFragment == null) {
                    mFormFragment = new FormFragment();
                    transaction.add(R.id.fl_content, mFormFragment);
                }
                transaction.show(mFormFragment);
                mHouseListFoot.setChecked(false);
                mFormFoot.setChecked(true);
                mUserFoot.setChecked(false);
                mTool.setChecked(false);
            }
            break;
            case 2: {
                if (mUserFragment == null) {
                    mUserFragment = new UserCenterFragment();
                    transaction.add(R.id.fl_content, mUserFragment);
                }
                transaction.show(mUserFragment);
                mHouseListFoot.setChecked(false);
                mFormFoot.setChecked(false);
                mUserFoot.setChecked(true);
                mTool.setChecked(false);
            }
            break;
            case 3: {
                if (mToolFragment == null) {
                    mToolFragment = new ToolFragment();
                    transaction.add(R.id.fl_content, mToolFragment);
                }
                transaction.show(mToolFragment);
                mHouseListFoot.setChecked(false);
                mFormFoot.setChecked(false);
                mUserFoot.setChecked(false);
                mTool.setChecked(true);
            }
            break;
            default:
                break;
        }
        transaction.commitAllowingStateLoss();// 提交更改
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.fbv_list: {
                changeIndex(0);
            }
            break;
            case R.id.fbv_form: {
                changeIndex(1);
            }
            break;
            case R.id.fbv_user: {
                changeIndex(2);
            }
            break;
            case R.id.fbv_tool: {
                changeIndex(3);
            }
            break;
            default:
                break;
        }
    }
}
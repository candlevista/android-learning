package com.example.androiddemo.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.example.androiddemo.R;
import com.example.androiddemo.adapter.SecondTableAdapter;
import com.example.androiddemo.constant.PathConstant;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@Route(path = PathConstant.SECOND)
public class SecondActivity extends AppCompatActivity {

    private RecyclerView tableV;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        initSubviews();


    }

    void initSubviews() {
        tableV = findViewById(R.id.rv_table);
        String[] array = {"表单", "列表", "cherry"};
        List<String> datas = Arrays.asList(array);
        SecondTableAdapter adapter = new SecondTableAdapter(datas, new SecondTableAdapter.ItemClickListener() {
            @Override
            public void onClickItem(View view, int position) {
                switch (position) {
                    case 0:
                        ARouter.getInstance().build(PathConstant.FORM).navigation();
                        break;
                    default:
                        ARouter.getInstance().build(PathConstant.LIST).navigation();
                        break;
                }
                Toast.makeText(SecondActivity.this, "点击"+position, Toast.LENGTH_SHORT).show();
            }
        });

        LinearLayoutManager manager = new LinearLayoutManager(this);
        manager.setOrientation(LinearLayoutManager.VERTICAL);//默认
        tableV.setLayoutManager(manager);
        // 当rv大小不随内容多少而变化时，设置该值，避免不必要的调用requestLayout，优化性能
        tableV.setHasFixedSize(true);
        tableV.setAdapter(adapter);
    }
}
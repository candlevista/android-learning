package com.example.androiddemo.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.example.androiddemo.R;
import com.example.androiddemo.adapter.NetworkListAdapter;
import com.example.androiddemo.constant.PathConstant;
import com.example.androiddemo.entity.NetworkListEntity;
import com.scwang.smart.refresh.footer.ClassicsFooter;
import com.scwang.smart.refresh.header.ClassicsHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Route(path = PathConstant.LIST)
public class NetworkListActivity extends AppCompatActivity {

    RecyclerView mTableView;
    NetworkListAdapter mAdapter;
    RefreshLayout mRefreshLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_network_list);
        initSubviews();
        mRefreshLayout.autoRefresh();
    }

    private void initSubviews() {
        mTableView = findViewById(R.id.rv_table);
        // 刷新
        RefreshLayout refreshLayout = findViewById(R.id.sr_refresh);
        refreshLayout.setRefreshHeader(new ClassicsHeader(this));
        refreshLayout.setRefreshFooter(new ClassicsFooter(this));
        refreshLayout.setOnRefreshListener(new OnRefreshListener() {
            @Override
            public void onRefresh(RefreshLayout refreshlayout) {
                initDatas();
            }
        });
        refreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            @Override
            public void onLoadMore(RefreshLayout refreshlayout) {
                initDatas();
            }
        });
        mRefreshLayout = refreshLayout;

        // 网格布局：GridLayoutManager
        LinearLayoutManager manager = new LinearLayoutManager(this);
        manager.setOrientation(LinearLayoutManager.VERTICAL);//默认
        mTableView.setLayoutManager(manager);
        // 当rv大小不随内容多少而变化时，设置该值，避免不必要的调用requestLayout，优化性能
        mTableView.setHasFixedSize(true);

        mAdapter = new NetworkListAdapter(this);
        mTableView.setAdapter(mAdapter);


    }

    private void initDatas() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    InputStream inputStream = getAssets().open("house_list.json");
                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                    String line;
                    StringBuilder builder = new StringBuilder();
                    while ((line = reader.readLine()) != null) {
                        builder.append(line);
                    }
                    String jsonStr = builder.toString();
                    JSONObject jsonObject = JSON.parseObject(jsonStr);
                    JSONObject data = jsonObject.getJSONObject("data");
                    JSONObject esfs = data.getJSONObject("esfs");
                    JSONArray arr = esfs.getJSONArray("data");
                    List<NetworkListEntity> entityList = arr.toJavaList(NetworkListEntity.class);

                    Thread.sleep(1000);

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            mRefreshLayout.finishRefresh();
                            mRefreshLayout.finishLoadMore();
                            mAdapter.setDatas(entityList);
                            mAdapter.notifyDataSetChanged();
                        }
                    });
                } catch (Exception e) {
                    Log.d("aa", e.toString());
                }
            }
        }).start();
    }
}
package com.example.androiddemo.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.ViewFlipper;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.example.androiddemo.R;
import com.example.androiddemo.adapter.BannerPriceAdapter;
import com.example.androiddemo.adapter.NetworkListAdapter;
import com.example.androiddemo.adapter.QuickSelectAdapter;
import com.example.androiddemo.constant.PathConstant;
import com.example.androiddemo.entity.NetworkListEntity;
import com.example.androiddemo.view.HouseFilterExpandView;
import com.example.androiddemo.view.HouseSectionView;
import com.google.android.material.appbar.AppBarLayout;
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
public class NetworkListActivity extends AppCompatActivity implements HouseSectionView.HouseSectionViewListener {

    HouseSectionView mSectionView;
    AppBarLayout mAppBarLayout;
    RecyclerView mBannerPriceRV;
    RecyclerView mQuickRV;
    RecyclerView mTableView;
    NetworkListAdapter mAdapter;
    RefreshLayout mRefreshLayout;
    HouseFilterExpandView mExpandV;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_network_list);
        initSubviews();
        mRefreshLayout.autoRefresh();
    }

    private void initSubviews() {
        mAppBarLayout = findViewById(R.id.al_filter);

        // 总价（万）：
        mBannerPriceRV = findViewById(R.id.rv_price_section);
        LinearLayoutManager manager = new LinearLayoutManager(this);
        manager.setOrientation(LinearLayoutManager.HORIZONTAL);//默认
        mBannerPriceRV.setLayoutManager(manager);
        // 当rv大小不随内容多少而变化时，设置该值，避免不必要的调用requestLayout，优化性能
        mBannerPriceRV.setHasFixedSize(true);
        BannerPriceAdapter priceAdapter = new BannerPriceAdapter(this);
        mBannerPriceRV.setAdapter(priceAdapter);

        // 筛选控件
        mSectionView = findViewById(R.id.include_filter);
        mSectionView.setListener(this);

        // 快速筛选
        // 自定义view内的空间也能直接被activity获取
        mQuickRV = findViewById(R.id.rv_quick_select);
        manager = new LinearLayoutManager(this);
        manager.setOrientation(LinearLayoutManager.HORIZONTAL);//默认
        mQuickRV.setLayoutManager(manager);
        // 当rv大小不随内容多少而变化时，设置该值，避免不必要的调用requestLayout，优化性能
        mQuickRV.setHasFixedSize(true);
        QuickSelectAdapter quickSelectAdapter = new QuickSelectAdapter(this);
        mQuickRV.setAdapter(quickSelectAdapter);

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

        manager = new LinearLayoutManager(this);
        manager.setOrientation(LinearLayoutManager.VERTICAL);//默认
        mTableView.setLayoutManager(manager);
        // 当rv大小不随内容多少而变化时，设置该值，避免不必要的调用requestLayout，优化性能
        mTableView.setHasFixedSize(true);

        mAdapter = new NetworkListAdapter(this);
        mTableView.setAdapter(mAdapter);

        mExpandV = findViewById(R.id.vf_select_info);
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

    @Override
    public void onClickFilter(FilterType type) {
        mAppBarLayout.setExpanded(false);
        mExpandV.showAnima();
        switch (type) {
            case Area:
            {}
                break;
            case Price:
            {}
                break;
            case Door:
            {}
                break;
            case More:
            {}
                break;
            case Sort:
            {}
                break;
            default:
                break;
        }
    }
}
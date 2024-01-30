package com.example.androiddemo.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.example.androiddemo.R;
import com.example.androiddemo.adapter.BannerPriceAdapter;
import com.example.androiddemo.adapter.NetworkListAdapter;
import com.example.androiddemo.adapter.QuickSelectAdapter;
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
import java.util.List;

public class HouseListFragment extends Fragment implements HouseSectionView.HouseSectionViewListener {
    ConstraintLayout rootView;
    HouseSectionView mSectionView;
    AppBarLayout mAppBarLayout;
    RecyclerView mBannerPriceRV;
    RecyclerView mQuickRV;
    RecyclerView mTableView;
    NetworkListAdapter mAdapter;
    RefreshLayout mRefreshLayout;
    HouseFilterExpandView mExpandV;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return rootView;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        rootView = (ConstraintLayout)View.inflate(getContext(), R.layout.fragment_network_list, null);

        initSubviews();
        mRefreshLayout.autoRefresh();
    }

    private void initSubviews() {
        mAppBarLayout = rootView.findViewById(R.id.al_filter);

        // 总价（万）：
        mBannerPriceRV = rootView.findViewById(R.id.rv_price_section);
        LinearLayoutManager manager = new LinearLayoutManager(getContext());
        manager.setOrientation(LinearLayoutManager.HORIZONTAL);//默认
        mBannerPriceRV.setLayoutManager(manager);
        // 当rv大小不随内容多少而变化时，设置该值，避免不必要的调用requestLayout，优化性能
        mBannerPriceRV.setHasFixedSize(true);
        BannerPriceAdapter priceAdapter = new BannerPriceAdapter(getContext());
        mBannerPriceRV.setAdapter(priceAdapter);

        // 筛选控件
        mSectionView = rootView.findViewById(R.id.include_filter);
        mSectionView.setListener(this);

        // 快速筛选
        // 自定义view内的空间也能直接被activity获取
        mQuickRV = rootView.findViewById(R.id.rv_quick_select);
        manager = new LinearLayoutManager(getContext());
        manager.setOrientation(LinearLayoutManager.HORIZONTAL);//默认
        mQuickRV.setLayoutManager(manager);
        // 当rv大小不随内容多少而变化时，设置该值，避免不必要的调用requestLayout，优化性能
        mQuickRV.setHasFixedSize(true);
        QuickSelectAdapter quickSelectAdapter = new QuickSelectAdapter(getContext());
        mQuickRV.setAdapter(quickSelectAdapter);

        mTableView = rootView.findViewById(R.id.rv_table);
        // 刷新
        RefreshLayout refreshLayout = rootView.findViewById(R.id.sr_refresh);
        refreshLayout.setRefreshHeader(new ClassicsHeader(getContext()));
        refreshLayout.setRefreshFooter(new ClassicsFooter(getContext()));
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

        manager = new LinearLayoutManager(getContext());
        manager.setOrientation(LinearLayoutManager.VERTICAL);//默认
        mTableView.setLayoutManager(manager);
        // 当rv大小不随内容多少而变化时，设置该值，避免不必要的调用requestLayout，优化性能
        mTableView.setHasFixedSize(true);

        mAdapter = new NetworkListAdapter(getContext());
        mTableView.setAdapter(mAdapter);

        mExpandV = rootView.findViewById(R.id.vf_select_info);
    }

    private void initDatas() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    InputStream inputStream = getContext().getAssets().open("house_list.json");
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

                    getActivity().runOnUiThread(new Runnable() {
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
            case Area: {
            }
            break;
            case Price: {
            }
            break;
            case Door: {
            }
            break;
            case More: {
            }
            break;
            case Sort: {
            }
            break;
            default:
                break;
        }
    }
}

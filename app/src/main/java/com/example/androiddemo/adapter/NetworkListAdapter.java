package com.example.androiddemo.adapter;

import android.content.Context;
import android.content.ContextParams;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.donkingliang.groupedadapter.adapter.GroupedRecyclerViewAdapter;
import com.donkingliang.groupedadapter.holder.BaseViewHolder;
import com.example.androiddemo.R;
import com.example.androiddemo.databinding.ItemNetworkListBinding;
import com.example.androiddemo.entity.NetworkListEntity;
import com.example.androiddemo.util.CommonUtil;
import com.example.androiddemo.util.DensityUtil;
import com.google.android.flexbox.FlexboxLayout;

import java.sql.Struct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NetworkListAdapter extends GroupedRecyclerViewAdapter {

    public static int FILTERVIEWID = 0x213;
    public static int BANNERVIEWID = 0x214;
    private List<NetworkListEntity> mDatas;
    private Context mContext;
    private QuickSelectAdapter mQuickAdapter;
    private BannerPriceAdapter mPriceAdapter;
    private BannerHouseAdapter mHouseAdapter;

    RequestOptions requestOptions = new RequestOptions()
            .placeholder(R.mipmap.default_house_img)
            .error(R.mipmap.default_house_img)
            .centerCrop()
            .fitCenter();

    public NetworkListAdapter(Context context) {
        super(context);
        mContext = context;
        mDatas = new ArrayList<>();
        mQuickAdapter = new QuickSelectAdapter(mContext);
        mPriceAdapter = new BannerPriceAdapter(mContext);
        mHouseAdapter = new BannerHouseAdapter(mContext);
    }

    public void setDatas(List<NetworkListEntity> datas) {
        this.mDatas = datas;
    }

    @Override
    public int getGroupCount() {
        return 2;
    }

    @Override
    public int getChildrenCount(int groupPosition) {
        if (groupPosition == 0) {
            return 1;
        }
        return mDatas.size();
    }

    @Override
    public boolean hasHeader(int groupPosition) {
        if (groupPosition == 1) {
            return true;
        }
        return false;
    }

    @Override
    public boolean hasFooter(int groupPosition) {
        return false;
    }

    @Override
    public int getHeaderViewType(int groupPosition) {
        if (groupPosition == 1) {
            return FILTERVIEWID;
        }
        return super.getHeaderViewType(groupPosition);
    }

    @Override
    public int getHeaderLayout(int viewType) {
        if (viewType == FILTERVIEWID) {
            return R.layout.view_house_section;
        }
        return 0;
    }

    @Override
    public int getFooterViewType(int groupPosition) {
        return super.getFooterViewType(groupPosition);
    }

    @Override
    public int getFooterLayout(int viewType) {
        return 0;
    }

    @Override
    public int getChildViewType(int groupPosition, int childPosition) {
        if (groupPosition == 0) {
            return R.layout.banner_network_list;
        } else {
            return R.layout.item_network_list;
        }
    }

    @Override
    public int getChildLayout(int viewType) {
        return viewType;
    }

    @Override
    public void onBindHeaderViewHolder(BaseViewHolder holder, int groupPosition) {
        if (groupPosition == 1) {
            RecyclerView recyclerView = holder.get(R.id.rv_quick_select);
            LinearLayoutManager manager = new LinearLayoutManager(mContext);
            manager.setOrientation(RecyclerView.HORIZONTAL);
            recyclerView.setLayoutManager(manager);
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(mQuickAdapter);
        }
    }

    @Override
    public void onBindFooterViewHolder(BaseViewHolder holder, int groupPosition) {

    }

    @Override
    public void onBindChildViewHolder(BaseViewHolder holder, int groupPosition, int childPosition) {
        if (groupPosition == 0) {
            RecyclerView priceRV = holder.get(R.id.rv_price_section);
            LinearLayoutManager manager = new LinearLayoutManager(mContext);
            manager.setOrientation(RecyclerView.HORIZONTAL);
            priceRV.setLayoutManager(manager);
            priceRV.setHasFixedSize(true);
            priceRV.setAdapter(mPriceAdapter);

            RecyclerView sectionHouseV = holder.get(R.id.rv_house);
            LinearLayoutManager sectionManager = new LinearLayoutManager(mContext);
            sectionManager.setOrientation(RecyclerView.HORIZONTAL);
            sectionHouseV.setLayoutManager(sectionManager);
            sectionHouseV.setHasFixedSize(true);
            sectionHouseV.setAdapter(mHouseAdapter);
        } else {
            NetworkListEntity model = mDatas.get(childPosition);
            // 给view填充数据实现方式一：绑定数据源，数据加工放到数据源那（ps：getBinding返回null，原因不知道）
//        ItemNetworkListBinding binding = holder.getBinding();
//        binding.setEntity(model);

            // 实现方式二：在adapter做数据加工
            ImageView mHouseImgV = holder.get(R.id.iv_house_img);
            TextView mTitleV = holder.get(R.id.tv_title);
            LinearLayout mTagLayout = holder.get(R.id.ll_tags);
            TextView mInfoV = holder.get(R.id.tv_info);
            TextView mSalePriceV = holder.get(R.id.tv_sale_price);
            TextView mRentPriceV = holder.get(R.id.tv_rent_price);
            FlexboxLayout mFeatureLayout = holder.get(R.id.fl_feature);

            Glide.with(mContext).load(model.imageUrl).apply(requestOptions).into(mHouseImgV);
            mTitleV.setText(model.title);

            List<String> infos = new ArrayList<>();
            if (model.room > 0 || model.parlor > 0) {
                String str = model.room + "室" + model.parlor + "厅";
                infos.add(str);
            }
            if (model.buildingArea > 0) {
                String str = CommonUtil.formantDot(model.buildingArea) + "㎡";
                infos.add(str);
            }
            if (!TextUtils.isEmpty(model.orientation)) {
                infos.add(model.orientation);
            }
            if (!TextUtils.isEmpty(model.comName)) {
                infos.add(model.comName);
            }
            // 标签
            mTagLayout.removeAllViews();
            for (int i = 0; i < infos.size(); i++) {
                String ele = infos.get(i);
                TextView tv = new TextView(mContext);
                tv.setText(ele);
                tv.setTextColor(ContextCompat.getColor(mContext, R.color.title33));
//                tv.setTextColor(Color.parseColor("#333333"));
                tv.setTextSize(12);
                tv.setGravity(Gravity.CENTER);
                tv.setLayoutParams(new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                ));
                tv.setSingleLine();
                tv.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
                mTagLayout.addView(tv);

                if (i != infos.size() - 1) {
                    View line = new View(mContext);
                    line.setBackgroundColor(Color.parseColor("#d4d4d4"));
                    LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                            1,
                            LinearLayout.LayoutParams.MATCH_PARENT
                    );
                    params.setMargins(
                            DensityUtil.dip2px(3),
                            DensityUtil.dip2px(6),
                            DensityUtil.dip2px(3),
                            DensityUtil.dip2px(6)
                    );
                    line.setLayoutParams(params);
                    mTagLayout.addView(line);
                }
            }
            if (!TextUtils.isEmpty(model.nearbyTraffic)) {
                mInfoV.setVisibility(View.VISIBLE);
                mInfoV.setText(model.nearbyTraffic);
            } else {
                mInfoV.setVisibility(View.GONE);
            }
            // 售价
            SpannableString preStr = CommonUtil.attrStr("挂牌价", ContextCompat.getColor(mContext, R.color.tint), 11, Typeface.NORMAL);
            SpannableString priceStr = CommonUtil.attrStr(CommonUtil.formantDot(model.salePrice), ContextCompat.getColor(mContext, R.color.tint), 18, Typeface.NORMAL);
            SpannableString unitStr = CommonUtil.attrStr("万", ContextCompat.getColor(mContext, R.color.tint), 11, Typeface.NORMAL);

            SpannableStringBuilder builder = new SpannableStringBuilder();
            builder.append(preStr);
            builder.append(priceStr);
            builder.append(unitStr);
            mSalePriceV.setText(builder);
            // 租价
            mRentPriceV.setText(model.saleUnitPrice + "元/㎡");
            // 底部标签
            mFeatureLayout.removeAllViews();
            List<String> features = new ArrayList<>();
            features.add("精选好房");
            if (!TextUtils.isEmpty(model.tags)) {
                String[] tags = model.tags.split("@");
                Collections.addAll(features, tags);
                Collections.addAll(features, tags);
                Collections.addAll(features, tags);
            }
            for (String ele : features) {
                TextView tv = new TextView(mContext);
                tv.setText(ele);
                tv.setPadding(
                        DensityUtil.dip2px(5),
                        DensityUtil.dip2px(0.5f),
                        DensityUtil.dip2px(5),
                        DensityUtil.dip2px(0.5f)
                );
                tv.setTextSize(10);
                if (ele == "精选好房") {
                    tv.setTextColor(Color.WHITE);
                    tv.setBackground(ResourcesCompat.getDrawable(mContext.getResources(), R.drawable.bg_tag_bmhf, null));
                } else {
                    tv.setTextColor(Color.parseColor("#999999"));
                    tv.setBackground(ResourcesCompat.getDrawable(mContext.getResources(), R.drawable.bg_tag_normal, null));
                }
                FlexboxLayout.LayoutParams params = new FlexboxLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        DensityUtil.dip2px(15)
                );
                params.setMargins(0, 0, DensityUtil.dip2px(5), DensityUtil.dip2px(5));
                tv.setLayoutParams(params);
                mFeatureLayout.addView(tv);
            }
        }
    }
}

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
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.androiddemo.R;
import com.example.androiddemo.entity.NetworkListEntity;
import com.example.androiddemo.util.CommonUtil;
import com.example.androiddemo.util.DensityUtil;
import com.google.android.flexbox.FlexboxLayout;

import java.sql.Struct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NetworkListAdapter extends RecyclerView.Adapter<NetworkListAdapter.ViewHolder> {

    private List<NetworkListEntity> mDatas;
    private Context mContext;

    public NetworkListAdapter(Context context) {
        super();
        mContext = context;
        mDatas = new ArrayList<>();
    }

    public void setDatas(List<NetworkListEntity> datas) {
        this.mDatas = datas;
    }

    @NonNull
    @Override
    public NetworkListAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.item_network_list, parent, false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull NetworkListAdapter.ViewHolder holder, int position) {
        NetworkListEntity entity = mDatas.get(position);
        holder.setEntity(entity, mContext);
    }

    @Override
    public int getItemCount() {
        return mDatas.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView mHouseImgV;
        TextView mTitleV;
        LinearLayout mTagLayout;
        TextView mInfoV;
        TextView mSalePriceV;
        TextView mRentPriceV;
        FlexboxLayout mFeatureLayout;
        RequestOptions requestOptions = new RequestOptions()
                .placeholder(R.mipmap.default_house_img)
                .error(R.mipmap.default_house_img)
                .centerCrop()
                .fitCenter();

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            mHouseImgV = itemView.findViewById(R.id.iv_house_img);
            mTitleV = itemView.findViewById(R.id.tv_title);
            mTagLayout = itemView.findViewById(R.id.ll_tags);
            mInfoV = itemView.findViewById(R.id.tv_info);
            mSalePriceV = itemView.findViewById(R.id.tv_sale_price);
            mRentPriceV = itemView.findViewById(R.id.tv_rent_price);
            mFeatureLayout = itemView.findViewById(R.id.fl_feature);
        }

        public void setEntity(NetworkListEntity model, Context context) {
            Glide.with(context).load(model.imageUrl).apply(requestOptions).into(mHouseImgV);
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
                TextView tv = new TextView(context);
                tv.setText(ele);
                tv.setTextColor(ContextCompat.getColor(context, R.color.title33));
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
                    View line = new View(context);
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
            SpannableString preStr = CommonUtil.attrStr("挂牌价", ContextCompat.getColor(context, R.color.tint), 11, Typeface.NORMAL);
            SpannableString priceStr = CommonUtil.attrStr(CommonUtil.formantDot(model.salePrice), ContextCompat.getColor(context, R.color.tint), 18, Typeface.NORMAL);
            SpannableString unitStr = CommonUtil.attrStr("万", ContextCompat.getColor(context, R.color.tint), 11, Typeface.NORMAL);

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
                TextView tv = new TextView(context);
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
                    tv.setBackground(context.getResources().getDrawable(R.drawable.bg_tag_bmhf));
                } else {
                    tv.setTextColor(Color.parseColor("#999999"));
                    tv.setBackground(context.getResources().getDrawable(R.drawable.bg_tag_normal));
                }
                FlexboxLayout.LayoutParams params = new FlexboxLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        DensityUtil.dip2px(15)
                );
                params.setMargins(0,0,DensityUtil.dip2px(5), DensityUtil.dip2px(5));
                tv.setLayoutParams(params);
                mFeatureLayout.addView(tv);
            }
        }
    }
}

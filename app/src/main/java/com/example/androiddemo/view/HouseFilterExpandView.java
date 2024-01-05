package com.example.androiddemo.view;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;

import com.example.androiddemo.R;

public class HouseFilterExpandView extends RelativeLayout {

    private View mBgView;

    private Context mContext;

    public HouseFilterExpandView(Context context) {
        super(context);
        init(context);
    }

    public HouseFilterExpandView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public HouseFilterExpandView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public HouseFilterExpandView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(context);
    }

    private void init(Context context) {
        mContext = context;

        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        RelativeLayout root = (RelativeLayout) inflater.inflate(R.layout.view_house_filter_expand, this, true);
        mBgView = root.findViewById(R.id.v_expand_bg);

        HouseFilterExpandView self = this;
        mBgView.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                self.hideAnima();
            }
        });
    }

    public void showAnima() {
        this.setVisibility(VISIBLE);
        this.setAnimation(AnimationUtils.loadAnimation(mContext, R.anim.house_expand_menu_in));
    }

    public void hideAnima() {
        this.setVisibility(View.GONE);
        this.setAnimation(AnimationUtils.loadAnimation(mContext, R.anim.house_expand_menu_out));
    }
}

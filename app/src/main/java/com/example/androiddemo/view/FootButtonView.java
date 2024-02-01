package com.example.androiddemo.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;
import com.example.androiddemo.R;

public class FootButtonView extends RelativeLayout {

    private Context mContext;
    /**
     * 选中的字体颜色
     */
    private int onTextColor;
    /**
     * 默认或不选中的字体颜色
     */
    private int unTextColor;
    /**
     * 不被选中的图片
     */
    private int unTopImage;

    private String onText;

    private String lottieFile;
    /**
     * 图标
     */
    private LottieAnimationView selImgV;
    /**
     * 文本
     */
    private TextView txt_content;
    /**
     * 新改版图标
     */
    private ImageView norImgV;

    private View rootView;

    public FootButtonView(Context context) {
        this(context, null, 0, 0);
    }

    public FootButtonView(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 0);
    }

    public FootButtonView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public FootButtonView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        mContext = context;
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.footBtn);

        onTextColor = typedArray.getResourceId(R.styleable.footBtn_OnTextColor, R.color.tint);
        unTextColor = typedArray.getResourceId(R.styleable.footBtn_UnTextColor, R.color.black);
        unTopImage = typedArray.getResourceId(R.styleable.footBtn_UnTopImages, R.mipmap.ic_launcher);
        onText = typedArray.getString(R.styleable.footBtn_Text);
        lottieFile = typedArray.getString(R.styleable.footBtn_lottieAnim);

        rootView = View.inflate(context, R.layout.view_footbtn, this);
        selImgV = rootView.findViewById(R.id.foot_img_icon);
        txt_content = rootView.findViewById(R.id.foot_txt_content);
        norImgV = rootView.findViewById(R.id.foot_static_img);

        typedArray.recycle();

        initDatas();
    }

    private void initDatas() {
        norImgV.setBackgroundResource(unTopImage);
        selImgV.setAnimation(lottieFile);
        txt_content.setText(onText);
    }

    public void setChecked(boolean isChecked) {
        if (isChecked) {
            norImgV.setVisibility(INVISIBLE);
            selImgV.setVisibility(VISIBLE);
            selImgV.playAnimation();
            txt_content.setTextColor(onTextColor);
        } else {
            norImgV.setVisibility(VISIBLE);
            selImgV.setVisibility(INVISIBLE);
            selImgV.cancelAnimation();
            txt_content.setTextColor(unTextColor);
        }
    }
}

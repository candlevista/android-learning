package com.example.androiddemo.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;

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
     * 选中的图片
     */
    private int onTopImage;
    /**
     * 不被选中的图片
     */
    private int unTopImage;
    /**
     * 图标
     */
    private LottieAnimationView img_icon;
    /**
     * 文本
     */
    private TextView txt_content;
    /**
     * 新改版图标
     */
    private ImageView img_icon_new;

    public FootButtonView(Context context) {
        this(context, null, 0, 0);
    }

    public FootButtonView(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 0);
    }

    public FootButtonView(Context context, AttributeSet attrs, int/**/ defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public FootButtonView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);


    }
}

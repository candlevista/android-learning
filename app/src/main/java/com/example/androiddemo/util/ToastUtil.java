package com.example.androiddemo.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.androiddemo.R;
import com.example.androiddemo.application.BaseApplicationLike;

/**
 * 提示工具类
 * WQ on 2016/1/15
 * wq@jjshome.com
 */
public class ToastUtil {
    private static Toast mToast;

    /**
     * 中心显示toast
     *
     * @param context
     * @param text    描述信息
     */
    public static void showToast(Context context, String text) {
        if (context == null) {
            return;
        }
//        showToast(context, text, false);
        showSingletonToast(context, text, false);
    }

//    /**
//     * 中心显示toast 自定义显示时间
//     *
//     * @param context
//     * @param text    描述信息
//     */
//    public static void showToast(Context context, String text, int time) {
//        if (context == null) {
//            return;
//        }
//        try {
//            Toast toast;
//            toast = Toast.makeText(context, text, time);
//            View view = toast.getView();
//            view.getBackground().setAlpha(160);
//            toast.setView(view);
//            toast.setGravity(Gravity.CENTER, 0, 0);
//            toast.show();
//        } catch (Exception e) {
//        }
//    }

//    /**
//     * 中心显示toast
//     *
//     * @param context
//     * @param text       描述信息
//     * @param isLongShow 是否长时间显示
//     */
//    public static void showToast(Context context, String text, boolean isLongShow) {
//        if (context == null) {
//            return;
//        }
//        try {
//            Toast toast;
//            if (isLongShow) {
//                toast = Toast.makeText(context, text, Toast.LENGTH_LONG);
//            } else {
//                toast = Toast.makeText(context, text, Toast.LENGTH_SHORT);
//            }
//            View view = toast.getView();
//            view.getBackground().setAlpha(160);
//            toast.setView(view);
//            toast.setGravity(Gravity.CENTER, 0, 0);
//            toast.show();
//        } catch (Exception e) {
//        }
//    }


    /**
     * 只显示最近的toast信息
     *
     * @param context
     * @param text    描述信息
     */
    public static void showSingletonToast(Context context, String text) {
        if (context == null) {
            return;
        }
        showSingletonToast(context, text, false);
    }


    /**
     * 只显示最近的toast信息
     *
     * @param context
     * @param text    描述信息
     */
    public static void showSingletonToast(Activity context, String text) {
        if (context == null) {
            return;
        }
        showSingletonToast(context, text, false);
    }

    public static void showSingletonToasts(Activity context, String text) {
        if (context == null) {
            return;
        }
        showSingletonToasts(context, text, false);
    }

    public static void showSingletonToasts(String text) {
        if (TextUtils.isEmpty(text)) {
            return;
        }
        Context context = BaseApplicationLike.getInstanceApplication();
        if (context == null) {
            return;
        }
        showSingletonToasts(context, text, false);
    }

    /**
     * 只显示最近的toast信息
     *
     * @param text 描述信息
     */
    public static void showSingletonToast(String text, boolean isLongShow) {
        if (TextUtils.isEmpty(text)) {
            return;
        }
        Context context = BaseApplicationLike.getInstanceApplication();
        if (context == null) {
            return;
        }
        showSingletonToast(context, text, isLongShow);
    }

    /**
     * 只显示最近的toast信息
     *
     * @param text 描述信息
     */
    public static void showSingletonToast(String text) {
        if (TextUtils.isEmpty(text)) {
            return;
        }
        Context context = BaseApplicationLike.getInstanceApplication();
        if (context == null) {
            return;
        }
        showSingletonToast(context, text, false);
    }

    public static void showSingletonToast(String text, int alpha) {
        if (TextUtils.isEmpty(text)) {
            return;
        }
        Context context = BaseApplicationLike.getInstanceApplication();
        if (context == null) {
            return;
        }
        showSingletonToast(context, text, false, alpha);

    }

    /**
     * 只显示最近的toast信息
     *
     * @param context
     * @param text       描述信息
     * @param isLongShow 是否长时间显示
     */
    public static void showSingletonToast(Context context, String text, boolean isLongShow) {
        if (context == null) {
            return;
        }
        try {
            Toast toast = getSingletonToast(context, text, isLongShow);
            toast.setText(text);
//            View view = toast.getView();
//            view.getBackground().setAlpha(160);
//            toast.setView(view);
//            toast.setGravity(Gravity.CENTER, 0, 0);
            if (context instanceof Activity) {
                if (((Activity) context).isFinishing()) {
                    return;
                }
            }
            toast.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showSingletonToasts(Context context, String text, boolean isLongShow) {
        if (context == null) {
            return;
        }
        try {
            Toast toast = getSingletonToast(context, text, isLongShow);
            toast.setText(text);
//            View view = toast.getView();
//            view.getBackground().setAlpha(160);
//            toast.setView(view);
            toast.setGravity(Gravity.CENTER, 0, 0);
            if (context instanceof Activity) {
                if (((Activity) context).isFinishing()) {
                    return;
                }
            }
            toast.show();
        } catch (Exception e) {
        }
    }

    /**
     * 只显示最近的toast信息
     *
     * @param context
     * @param text       描述信息
     * @param isLongShow 是否长时间显示
     */
    public static void showSingletonToast(Context context, String text, boolean isLongShow, int alpha) {
        if (context == null) {
            return;
        }
        try {
            Toast toast = getSingletonToast(context, text, isLongShow);
            toast.setText(text);
//            View view = toast.getView();
//            view.getBackground().setAlpha(alpha);
//            toast.setView(view);
//            toast.setGravity(Gravity.CENTER, 0, 10);
            if (context instanceof Activity) {
                if (((Activity) context).isFinishing()) {
                    return;
                }
            }
            toast.show();
        } catch (Exception e) {
        }
    }


    private static Toast getSingletonToast(Context context, String text, boolean isLongShow) {
//        if (mToast == null) {
//
//        } else {
//            mToast.setText(text);
//        }
        if (Build.VERSION.SDK_INT == Build.VERSION_CODES.N_MR1) {
            mToast = ToastCompat.makeText(context, text, Toast.LENGTH_SHORT);
        } else {
            mToast = Toast.makeText(context, text, Toast.LENGTH_SHORT);
        }
        if (isLongShow) {
            mToast.setDuration(Toast.LENGTH_LONG);
        } else {
            mToast.setDuration(Toast.LENGTH_SHORT);
        }
        return mToast;
    }

    public static void showCustomViewToast(Context context, String text, int imgResourceId, boolean isLongShow, boolean isCenterShow) {
        if (context == null) {
            return;
        }
        try {
            View view = LayoutInflater.from(context).inflate(R.layout.custom_toast_view, null);
            ImageView imageView = view.findViewById(R.id.img);
            if (imgResourceId == -1) {
                imageView.setVisibility(View.GONE);
            } else {
                imageView.setVisibility(View.VISIBLE);
                imageView.setImageBitmap(BitmapFactory.decodeResource(context.getResources(), imgResourceId));
            }
            TextView textView = view.findViewById(R.id.text);
            textView.setText(text);
            Toast toast = getSingletonToast(context, text, isLongShow);
            toast.setView(view);
            if (isCenterShow) {
                toast.setGravity(Gravity.CENTER, 0, 10);
            }
            if (context instanceof Activity) {
                if (((Activity) context).isFinishing()) {
                    return;
                }
            }
            toast.show();
        } catch (Exception e) {
        }
    }

}

package com.example.androiddemo.util;

import android.app.ActivityManager;
import android.content.Context;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;

import java.text.DecimalFormat;
import java.util.List;

public class CommonUtil {
    /**
     * 格式化小数点位数
     *
     * @param value
     * @return
     */
    public static String formantDot(double value) {
        String result;
        if (value == 0) {
            return 0 + "";
        }
        DecimalFormat df;
        if (value < 1) {
            df = new DecimalFormat("0.00");
        } else {
            df = new DecimalFormat(".00");
        }
        result = df.format(value);
        if (result.indexOf(".") > 0) {
            result = result.replaceAll("0+?$", "");
            result = result.replaceAll("[.]$", "");
        }
        return result;
    }

    public static SpannableString attrStr(String str, int color, int fontSize, int typeface) {
        SpannableString mstr = new SpannableString(str);
        mstr.setSpan(new AbsoluteSizeSpan(fontSize, true), 0, mstr.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        mstr.setSpan(new ForegroundColorSpan(color), 0, mstr.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
        mstr.setSpan(new StyleSpan(typeface), 0, mstr.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);

        return mstr;
    }

    /**
     * 判断某个服务是否正在运行的方法
     *
     * @param serviceName 是包名+服务的类名（例如：net.loonggg.testbackstage.TestService）
     * @return true代表正在运行，false代表服务没有正在运行
     */
    public static boolean isServiceWork(Context mContext, String serviceName) {
        boolean isWork = false;
        ActivityManager myAM = (ActivityManager) mContext.getSystemService(Context.ACTIVITY_SERVICE);
        List<ActivityManager.RunningServiceInfo> myList = myAM.getRunningServices(40);
        if (myList.size() <= 0) {
            return false;
        }
        for (int i = 0; i < myList.size(); i++) {
            String mName = myList.get(i).service.getClassName().toString();
            if (mName.equals(serviceName)) {
                isWork = true;
                break;
            }
        }
        return isWork;
    }
}

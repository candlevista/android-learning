package com.example.androiddemo.util;

import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;

import java.text.DecimalFormat;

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
}

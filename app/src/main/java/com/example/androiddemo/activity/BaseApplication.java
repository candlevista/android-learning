package com.example.androiddemo.activity;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.multidex.MultiDexApplication;

import com.alibaba.android.arouter.launcher.ARouter;
import com.example.androiddemo.BuildConfig;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BaseApplication extends MultiDexApplication {

    protected static BaseApplication instance;

    public static BaseApplication getInstance() {
        return instance;
    }

    @Override
    public void onCreate() {
        super.onCreate();

        instance = this;

        // 设置UncaughtExceptionHandler来捕获异常
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(@NonNull Thread thread, @NonNull Throwable ex) {
                // 保存Crash日志
                String stackTrace = Log.getStackTraceString(ex);
                saveCrashLog(stackTrace);

                // 等待500毫秒，让日志保存完毕
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // 退出应用
                System.exit(0);
            }
        });

        if (BuildConfig.DEBUG) {           // 这两行必须写在init之前，否则这些配置在init过程中将无效
            ARouter.openLog();     // 打印日志
            ARouter.openDebug();   // 开启调试模式(如果在InstantRun模式下运行，必须开启调试模式！线上版本需要关闭,否则有安全风险)
        }
        ARouter.init(this); // 尽可能早，推荐在Application中初始化
    }

    // 保存Crash日志到文件
    private void saveCrashLog(String log) {
        try {
            SimpleDateFormat formate = new SimpleDateFormat("yyyy.MM.dd_HH_mm_ss");
            String today = formate.format(new Date());
            File file = new File(getExternalFilesDir(null), today+"_crash.log");
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            bw.write(log);
            bw.flush();
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

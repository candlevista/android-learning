package com.example.androiddemo.application;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.multidex.MultiDex;

import com.alibaba.android.arouter.launcher.ARouter;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.common.BaiduMapSDKException;
import com.example.androiddemo.BuildConfig;
import com.example.androiddemo.entity.DaoMaster;
import com.example.androiddemo.entity.DaoSession;
import com.example.androiddemo.service.DatabaseService;
import com.example.androiddemo.util.CommonUtil;
import com.example.androiddemo.util.TinkerManager;
import com.tencent.tinker.entry.DefaultApplicationLike;
import com.xingin.xhssharesdk.callback.XhsShareRegisterCallback;
import com.xingin.xhssharesdk.core.XhsShareSdk;
import com.xingin.xhssharesdk.model.config.XhsShareGlobalConfig;
import com.zhy.http.okhttp.OkHttpUtils;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;

public class BaseApplicationLike extends DefaultApplicationLike {

    protected static BaseApplicationLike instance;
    private Application application;

    public BaseApplicationLike(Application application, int tinkerFlags, boolean tinkerLoadVerifyFlag, long applicationStartElapsedTime, long applicationStartMillisTime, Intent tinkerResultIntent) {
        super(application, tinkerFlags, tinkerLoadVerifyFlag, applicationStartElapsedTime, applicationStartMillisTime, tinkerResultIntent);
    }

    public static BaseApplicationLike getInstance() {
        return instance;
    }

    public static Application getInstanceApplication() {
        return getInstance().application;
    }

    @Override
    public void onCreate() {
        super.onCreate();

        instance = this;
        application = getApplication();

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
        initConfig();
        initDataBase();
        loadingDataToDB();
    }

    @Override
    public void onBaseContextAttached(Context base) {
        super.onBaseContextAttached(base);
        MultiDex.install(base);

        TinkerManager.setTinkerApplicationLike(this);

        //should set before tinker is installed
        TinkerManager.setUpgradeRetryEnable(true);

        //installTinker after load multiDex
        //or you can put com.tencent.tinker.** to main dex
        TinkerManager.sampleInstallTinker(this);
    }

    private void initConfig() {
        if (BuildConfig.DEBUG) {           // 这两行必须写在init之前，否则这些配置在init过程中将无效
            ARouter.openLog();     // 打印日志
            ARouter.openDebug();   // 开启调试模式(如果在InstantRun模式下运行，必须开启调试模式！线上版本需要关闭,否则有安全风险)
        }
        ARouter.init(application); // 尽可能早，推荐在Application中初始化

        OkHttpClient okHttpClient = new OkHttpClient.Builder()
//                .addInterceptor(new LoggerInterceptor("TAG"))
                .connectTimeout(10000L, TimeUnit.MILLISECONDS)
                .readTimeout(10000L, TimeUnit.MILLISECONDS)
                //其他配置
                .build();

        OkHttpUtils.initClient(okHttpClient);
        // 百度地图
        SDKInitializer.setAgreePrivacy(application, true);
        try {
            // 在使用 SDK 各组间之前初始化 context 信息，传入 ApplicationContext
            SDKInitializer.initialize(application);
            SDKInitializer.setCoordType(CoordType.BD09LL);
        } catch (BaiduMapSDKException e) {

        }
    
        XhsShareGlobalConfig config = new XhsShareGlobalConfig();
        config.setEnableLog(true);
        config.setClearCacheWhenShareComplete(true);
        XhsShareSdk.registerApp(application, "aserbao", config, new XhsShareRegisterCallback() {
            @Override
            public void onSuccess() {

            }

            @Override
            public void onError(int i, String s, @Nullable Exception e) {

            }
        });
    }

    private void initDataBase() {
        DaoMaster.DevOpenHelper helper = new DaoMaster.DevOpenHelper(application, "aserbao.db");
        SQLiteDatabase db = helper.getWritableDatabase();
        DaoMaster daoMaster = new DaoMaster(db);
        daoSession = daoMaster.newSession();
    }

    private void loadingDataToDB() {
        if (!CommonUtil.isServiceWork(application.getApplicationContext(), "com.example.androiddemo.service.DatabaseService")) {
            Intent intent = new Intent(application.getApplicationContext(), DatabaseService.class);
            application.startService(intent);
        }
    }

    private DaoSession daoSession;

    public DaoSession getDaoSession() {
        return daoSession;
    }

    // 保存Crash日志到文件
    private void saveCrashLog(String log) {
        try {
            SimpleDateFormat formate = new SimpleDateFormat("yyyy.MM.dd_HH_mm_ss");
            String today = formate.format(new Date());
            File file = new File(application.getExternalFilesDir(null), today+"_crash.log");
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            bw.write(log);
            bw.flush();
            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

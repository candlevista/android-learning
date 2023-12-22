package com.example.androiddemo.service;

import android.app.Application;
import android.content.Intent;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.JobIntentService;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONPObject;
import com.example.androiddemo.activity.BaseApplication;
import com.example.androiddemo.entity.PlaceEntity;
import com.example.androiddemo.entity.PlaceEntityDao;
import com.example.androiddemo.entity.StationEntityDao;
import com.example.androiddemo.entity.SubwayEntity;
import com.example.androiddemo.entity.SubwayEntityDao;
import com.zhy.http.okhttp.OkHttpUtils;
import com.zhy.http.okhttp.callback.StringCallback;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

import okhttp3.Call;

public class DatabaseService extends JobIntentService {

    @Override
    protected void onHandleWork(@NonNull Intent intent) {

    }

    @Override
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        fetchPlaceRequest(startId);
        return START_REDELIVER_INTENT;
    }

    private void fetchPlaceRequest(int startId) {
        try {
            InputStream inputStream = getAssets().open("city.json");
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            String line;
            StringBuilder builder = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }
            String jsonStr = builder.toString();
            List<PlaceEntity> placeEntityList = JSON.parseArray(jsonStr, PlaceEntity.class);
            PlaceEntityDao placeEntityDao = BaseApplication.getInstance().getDaoSession().getPlaceEntityDao();
            placeEntityDao.insertOrReplaceInTx(placeEntityList);
        } catch (Exception e) {
            e.printStackTrace();
        }
        fetchRailRequest(startId);
    }

    private void fetchRailRequest(int startId) {
        OkHttpUtils.get().url("https://imgcloud.leyoujia.com/fangyuan-subway-source.json").build().execute(new StringCallback() {
            @Override
            public void onError(Call call, Exception e, int id) {

            }

            @Override
            public void onResponse(String response, int id) {
                try {
                    List<SubwayEntity> array = JSON.parseArray(response, SubwayEntity.class);
                    SubwayEntityDao dao = BaseApplication.getInstance().getDaoSession().getSubwayEntityDao();
                    dao.insertOrReplaceInTx(array);

                    for (int i = 0; i < array.size(); i++) {
                        SubwayEntity subway = array.get(i);
                        StationEntityDao stationEntityDao = BaseApplication.getInstance().getDaoSession().getStationEntityDao();
                        stationEntityDao.insertOrReplaceInTx(subway.getStation());
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                stopSelf(startId);
            }
        });
    }
}

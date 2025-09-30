package com.example.androiddemo.activity;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.example.androiddemo.R;
import com.example.androiddemo.constant.PathConstant;
import com.jni.FFmpeg;

@Route(path = PathConstant.BLUETOOTH)
public class BlueToothActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bluetooth);

        TextView tv = findViewById(R.id.tv_text);
        tv.setText(FFmpeg.run());
    }
}

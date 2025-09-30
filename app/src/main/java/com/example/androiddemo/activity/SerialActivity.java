package com.example.androiddemo.activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.example.androiddemo.R;
import com.example.androiddemo.constant.PathConstant;

@Route(path = PathConstant.SERIAL)
public class SerialActivity extends AppCompatActivity {
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_serial);
    }
}

package com.example.androiddemo.activity;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.example.androiddemo.R;
import com.example.androiddemo.adapter.UploadFileAdapter;
import com.example.androiddemo.constant.PathConstant;
import com.example.androiddemo.databinding.ActivityMainBinding;
import com.example.androiddemo.databinding.ActivitySecondBinding;
import com.example.androiddemo.entity.UploadFileEntity;
import com.example.androiddemo.util.DeviceUtils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import pub.devrel.easypermissions.EasyPermissions;

@Route(path = PathConstant.SECOND)
public class SecondActivity extends AppCompatActivity {

    private static final int ASK_PERM = 100;

    // 问题
    TextView wtTextV;
    // 建议
    TextView jyTextV;
    // 文字描述
    EditText wzmsEditText;
    // 字数
    TextView wzmsCount;
    // 上传附件
    GridView scfjView;
    // 附件
    UploadFileAdapter adapter;
    // 拍照
    ActivityResultLauncher<Uri> takePhotoLauncher;
    // 拍照图片路径
    private Uri photoUri;

    ActivityResultLauncher<String[]> chooseFileLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
        initBind();
        initDatas();
        initResultLauncher();
    }

    private void initBind() {
        wtTextV = findViewById(R.id.tv_fklx_wt);
        jyTextV = findViewById(R.id.tv_fklx_jy);
        wzmsEditText = findViewById(R.id.et_wzms_content);
        wzmsCount = findViewById(R.id.tv_wzms_count);
        scfjView = findViewById(R.id.gv_scfj_content);

        wtTextV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Drawable selDr = getResources().getDrawable(R.mipmap.common_icon_choose);
                selDr.setBounds(0, 0, selDr.getMinimumWidth(), selDr.getMinimumHeight());
                Drawable norDr = getResources().getDrawable(R.mipmap.select04);
                norDr.setBounds(0, 0, norDr.getMinimumWidth(), norDr.getMinimumHeight());

                wtTextV.getPaint().setFakeBoldText(true);
                wtTextV.setCompoundDrawables(selDr, null, null, null);
                jyTextV.getPaint().setFakeBoldText(false);
                jyTextV.setCompoundDrawables(norDr, null, null, null);
            }
        });
        // 建议
        jyTextV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Drawable selDr = getResources().getDrawable(R.mipmap.common_icon_choose);
                selDr.setBounds(0, 0, selDr.getMinimumWidth(), selDr.getMinimumHeight());
                Drawable norDr = getResources().getDrawable(R.mipmap.select04);
                norDr.setBounds(0, 0, norDr.getMinimumWidth(), norDr.getMinimumHeight());

                wtTextV.getPaint().setFakeBoldText(false);
                wtTextV.setCompoundDrawables(norDr, null, null, null);
                jyTextV.getPaint().setFakeBoldText(true);
                jyTextV.setCompoundDrawables(selDr, null, null, null);
            }
        });

        wzmsEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                wzmsCount.setText(s.length()+"/200");
            }
        });
    }

    private void initDatas() {
        adapter = new UploadFileAdapter(this, new UploadFileAdapter.UploadFileListener() {
            @Override
            public void deleteListener(int position) {
                adapter.datas.remove(position);
                adapter.notifyDataSetChanged();
            }

            @Override
            public void addItemListener() {
                takePicture();
//                String[] ddd = {"image/*", "video/*"};
//                chooseFileLauncher.launch(ddd);
            }

            @Override
            public void clickItemListener(int position, UploadFileEntity model) {

            }
        });
        scfjView.setAdapter(adapter);
    }

    private void initResultLauncher() {
        takePhotoLauncher = registerForActivityResult(new ActivityResultContracts.TakePicture(), new ActivityResultCallback<Boolean>() {
            @Override
            public void onActivityResult(Boolean result) {
                if (result) {   // 拍照成功
                    UploadFileEntity entity = new UploadFileEntity();
                    entity.uri = photoUri;
                    entity.type = UploadFileEntity.FileType.UploadFileTypeImage;
                    adapter.addData(entity);
                    adapter.notifyDataSetChanged();
                }
            }
        });

        chooseFileLauncher = registerForActivityResult(new ActivityResultContracts.OpenDocument(), new ActivityResultCallback<Uri>() {
            @Override
            public void onActivityResult(Uri result) {
                UploadFileEntity entity = new UploadFileEntity();
                entity.uri = result;
                entity.type = UploadFileEntity.FileType.UploadFileTypeImage;
                adapter.addData(entity);
                adapter.notifyDataSetChanged();
            }
        });
    }

    private void takePicture() {
        if (EasyPermissions.hasPermissions(SecondActivity.this, Manifest.permission.CAMERA)) {
            // 创建一个临时文件用于保存拍照后的照片
            File photoFile = createTempImageFile();

            // 创建用于保存照片的Uri
            if (photoFile != null) {

                photoUri = FileProvider.getUriForFile(this, DeviceUtils.getAppProcessName(this) + ".fileprovider", photoFile);
                // 启动拍照
                takePhotoLauncher.launch(photoUri);
            }
        } else {
            EasyPermissions.requestPermissions(SecondActivity.this, "需开启访问相机权限，方可使用拍照功能", ASK_PERM,
                    Manifest.permission.CAMERA);
        }
    }

    private File createTempImageFile() {
        // 创建一个临时文件用于保存拍照后的照片
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);

        try {
            return File.createTempFile(
                    imageFileName,
                    ".jpg",
                    storageDir
            );
        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
    }
}
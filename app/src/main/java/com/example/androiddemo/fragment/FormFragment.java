package com.example.androiddemo.fragment;

import android.Manifest;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;

import com.example.androiddemo.R;
import com.example.androiddemo.adapter.UploadFileAdapter;
import com.example.androiddemo.entity.UploadFileEntity;
import com.example.androiddemo.util.DeviceUtils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import pub.devrel.easypermissions.EasyPermissions;

public class FormFragment extends Fragment {
    private static final int ASK_PERM = 100;

    RelativeLayout rootView;

    ImageView leftBtn;

    TextView navTitle;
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

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return rootView;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        rootView = (RelativeLayout) View.inflate(getContext(), R.layout.fragment_form, null);
        initBind();
        initDatas();
        initResultLauncher();
    }

    private void initBind() {
        leftBtn = rootView.findViewById(R.id.left_btn);
        navTitle = rootView.findViewById(R.id.tv_nav_title);
        wtTextV = rootView.findViewById(R.id.tv_fklx_wt);
        jyTextV = rootView.findViewById(R.id.tv_fklx_jy);
        wzmsEditText = rootView.findViewById(R.id.et_wzms_content);
        wzmsCount = rootView.findViewById(R.id.tv_wzms_count);
        scfjView = rootView.findViewById(R.id.gv_scfj_content);

        leftBtn.setVisibility(View.GONE);
        navTitle.setText("表单");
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
        adapter = new UploadFileAdapter(getContext(), new UploadFileAdapter.UploadFileListener() {
            @Override
            public void deleteListener(int position) {
                adapter.datas.remove(position);
                adapter.notifyDataSetChanged();
            }

            @Override
            public void addItemListener() {
                String[] item = {"拍照", "相册"};
                AlertDialog.Builder alert = new AlertDialog.Builder(getContext());
                alert.setItems(item, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        if (i == 0) {
                            takePicture();
                        } else {
                            String[] ddd = {"image/*", "video/*"};
                            chooseFileLauncher.launch(ddd);
                        }
                    }
                });
                alert.show();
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
                if (result != null) {
                    UploadFileEntity entity = new UploadFileEntity();
                    entity.uri = result;
                    entity.type = UploadFileEntity.FileType.UploadFileTypeImage;
                    adapter.addData(entity);
                    adapter.notifyDataSetChanged();
                }
            }
        });
    }

    private void takePicture() {

        if (EasyPermissions.hasPermissions(getContext(), Manifest.permission.CAMERA)) {
            // 创建一个临时文件用于保存拍照后的照片
            File photoFile = createTempImageFile();

            // 创建用于保存照片的Uri
            if (photoFile != null) {

                photoUri = FileProvider.getUriForFile(getContext(), DeviceUtils.getAppProcessName(getContext()) + ".fileprovider", photoFile);
                // 启动拍照
                takePhotoLauncher.launch(photoUri);
            }
        } else {
            EasyPermissions.requestPermissions(getActivity(), "需开启访问相机权限，方可使用拍照功能", ASK_PERM,
                    Manifest.permission.CAMERA);
        }
    }

    private File createTempImageFile() {
        // 创建一个临时文件用于保存拍照后的照片
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
        File storageDir = getActivity().getExternalFilesDir(Environment.DIRECTORY_PICTURES);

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

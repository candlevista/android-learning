package com.example.androiddemo.entity;

import android.net.Uri;

import java.io.Serializable;

public class UploadFileEntity implements Serializable {
    public enum FileType {
        UploadFileTypeImage,
        UploadFileTypeVideo,
        UploadFileTypeAdd,
    }

    public FileType type;
    public Uri uri;
}

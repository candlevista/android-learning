package com.example.androiddemo.entity;

import android.net.Uri;

public class UploadFileEntity {
    public enum FileType {
        UploadFileTypeImage,
        UploadFileTypeVideo,
        UploadFileTypeAdd,
    }

    public FileType type;
    public Uri uri;
}

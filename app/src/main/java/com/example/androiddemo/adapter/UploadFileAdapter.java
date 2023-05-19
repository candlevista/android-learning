package com.example.androiddemo.adapter;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.androiddemo.R;
import com.example.androiddemo.entity.UploadFileEntity;

import java.util.ArrayList;
import java.util.List;

public class UploadFileAdapter extends BaseAdapter {

    public List<UploadFileEntity> datas;
    Context context;
    int maxCount = 5;
    UploadFileListener delListener;
    private RequestOptions requestOptions;

    public UploadFileAdapter(Context context, UploadFileListener delListener) {
        this.datas = new ArrayList<UploadFileEntity>();
        this.context = context;
        this.delListener = delListener;
        requestOptions = new RequestOptions()
                .placeholder(R.mipmap.default_house_img)
                .error(R.mipmap.default_house_img)
                .centerCrop()
                .fitCenter();
    }

    public int getSize() {
        return getCollectionDatas().size();
    }

    public void addData(UploadFileEntity data) {
        this.datas.add(data);
    }

    private List<UploadFileEntity> getCollectionDatas() {
        List<UploadFileEntity> collectionData = new ArrayList<UploadFileEntity>(this.datas);
        if (this.datas.size() < maxCount) {
            Uri imageUri = Uri.parse(ContentResolver.SCHEME_ANDROID_RESOURCE +
                    "://" + context.getResources().getResourcePackageName(R.mipmap.e_quick_add_img)
                    + '/' + context.getResources().getResourceTypeName(R.mipmap.e_quick_add_img)
                    + '/' + context.getResources().getResourceEntryName(R.mipmap.e_quick_add_img));

            UploadFileEntity entity = new UploadFileEntity();
            entity.uri = imageUri;
            entity.type = UploadFileEntity.FileType.UploadFileTypeAdd;
            collectionData.add(entity);
        }
        return collectionData;
    }

    @Override
    public int getCount() {
        return getCollectionDatas().size();
    }

    @Override
    public Object getItem(int position) {
        return getCollectionDatas().get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        UploadFileViewHolder vh = null;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_upload, null);
            vh = new UploadFileViewHolder();
            vh.bgView = convertView.findViewById(R.id.iv_bg);
            vh.playView = convertView.findViewById(R.id.iv_play);
            vh.deleteView = convertView.findViewById(R.id.iv_delete);
            convertView.setTag(vh);
        } else  {
            vh = (UploadFileViewHolder)convertView.getTag();
        }
        vh.setModel(getCollectionDatas().get(position));
        vh.deleteView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (delListener != null) {
                    delListener.deleteListener(position);
                }
            }
        });
        vh.bgView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (delListener != null) {
                    UploadFileEntity model = getCollectionDatas().get(position);
                    if (model.type == UploadFileEntity.FileType.UploadFileTypeAdd) {
                        delListener.addItemListener();
                    } else  {
                        delListener.clickItemListener(position, model);
                    }
                }
            }
        });
        return convertView;
    }

    public interface UploadFileListener {
        void deleteListener(int position);
        void addItemListener();
        void clickItemListener(int position, UploadFileEntity model);
    }

    class UploadFileViewHolder {
        ImageView bgView;
        ImageView playView;
        ImageView deleteView;

        void setModel(UploadFileEntity model) {
            Glide.with(context).load(model.uri).apply(requestOptions).into(bgView);
            if (model.type == UploadFileEntity.FileType.UploadFileTypeAdd) {
                deleteView.setVisibility(View.GONE);
            } else {
                deleteView.setVisibility(View.VISIBLE);
            }
        }
    }
}

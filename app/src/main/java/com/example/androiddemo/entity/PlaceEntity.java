package com.example.androiddemo.entity;

import android.os.Parcel;
import android.os.Parcelable;

import org.greenrobot.greendao.annotation.Entity;
import org.greenrobot.greendao.annotation.Generated;
import org.greenrobot.greendao.annotation.Id;

@Entity
public class PlaceEntity implements Parcelable {
    private boolean status;

    private String updateDate;

    private Integer ordering;

    private Integer deeps;
    @Id
    private String code;

    private String nameSpell;

    private String name;

    private String parentCode;

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(String updateDate) {
        this.updateDate = updateDate;
    }

    public Integer getOrdering() {
        return ordering;
    }

    public void setOrdering(Integer ordering) {
        this.ordering = ordering;
    }

    public Integer getDeeps() {
        return deeps;
    }

    public void setDeeps(Integer deeps) {
        this.deeps = deeps;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNameSpell() {
        return nameSpell;
    }

    public void setNameSpell(String nameSpell) {
        this.nameSpell = nameSpell;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getParentCode() {
        return parentCode;
    }

    public void setParentCode(String parentCode) {
        this.parentCode = parentCode;
    }

    protected PlaceEntity(Parcel in) {
        status = in.readByte() != 0;
        updateDate = in.readString();
        if (in.readByte() == 0) {
            ordering = null;
        } else {
            ordering = in.readInt();
        }
        if (in.readByte() == 0) {
            deeps = null;
        } else {
            deeps = in.readInt();
        }
        code = in.readString();
        nameSpell = in.readString();
        name = in.readString();
        parentCode = in.readString();
    }

    @Generated(hash = 1879316395)
    public PlaceEntity(boolean status, String updateDate, Integer ordering,
            Integer deeps, String code, String nameSpell, String name,
            String parentCode) {
        this.status = status;
        this.updateDate = updateDate;
        this.ordering = ordering;
        this.deeps = deeps;
        this.code = code;
        this.nameSpell = nameSpell;
        this.name = name;
        this.parentCode = parentCode;
    }

    @Generated(hash = 1078778487)
    public PlaceEntity() {
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeByte((byte) (status ? 1 : 0));
        dest.writeString(updateDate);
        if (ordering == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(ordering);
        }
        if (deeps == null) {
            dest.writeByte((byte) 0);
        } else {
            dest.writeByte((byte) 1);
            dest.writeInt(deeps);
        }
        dest.writeString(code);
        dest.writeString(nameSpell);
        dest.writeString(name);
        dest.writeString(parentCode);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public boolean getStatus() {
        return this.status;
    }

    public static final Creator<PlaceEntity> CREATOR = new Creator<PlaceEntity>() {
        @Override
        public PlaceEntity createFromParcel(Parcel in) {
            return new PlaceEntity(in);
        }

        @Override
        public PlaceEntity[] newArray(int size) {
            return new PlaceEntity[size];
        }
    };
}

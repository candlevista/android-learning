package com.example.androiddemo.entity;

import android.os.Parcel;
import android.os.Parcelable;

import org.greenrobot.greendao.annotation.Entity;
import org.greenrobot.greendao.annotation.Id;
import org.greenrobot.greendao.annotation.Transient;

import java.util.List;
import org.greenrobot.greendao.annotation.Generated;

@Entity
public class SubwayEntity implements Parcelable {
    @Id
    private Long id;

    private String city;

    private String name;

    @Transient
    private List<StationEntity> station;

    @Generated(hash = 455215751)
    public SubwayEntity(Long id, String city, String name) {
        this.id = id;
        this.city = city;
        this.name = name;
    }

    @Generated(hash = 928650478)
    public SubwayEntity() {
    }

    protected SubwayEntity(Parcel in) {
        if (in.readByte() == 0) {
            id = null;
        } else {
            id = in.readLong();
        }
        city = in.readString();
        name = in.readString();
    }

    public static final Creator<SubwayEntity> CREATOR = new Creator<SubwayEntity>() {
        @Override
        public SubwayEntity createFromParcel(Parcel in) {
            return new SubwayEntity(in);
        }

        @Override
        public SubwayEntity[] newArray(int size) {
            return new SubwayEntity[size];
        }
    };

    public Long getId() {
        return this.id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getCity() {
        return this.city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public String getName() {
        return this.name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public List<StationEntity> getStation() {
        return station;
    }

    public void setStation(List<StationEntity> station) {
        this.station = station;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        if (id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(id);
        }
        parcel.writeString(city);
        parcel.writeString(name);
    }
}

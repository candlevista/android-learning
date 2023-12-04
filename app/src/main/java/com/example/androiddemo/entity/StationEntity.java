package com.example.androiddemo.entity;

import org.greenrobot.greendao.annotation.Entity;
import org.greenrobot.greendao.annotation.Id;
import org.greenrobot.greendao.annotation.Generated;

@Entity
public class StationEntity {
    @Id
    private Long id;// 3,

    private String name;// 罗湖地铁站,

    private long railId;// 1,

    private String lng;// 114.125506,

    private String lat;// 22.538737

    @Generated(hash = 1717647581)
    public StationEntity(Long id, String name, long railId, String lng,
            String lat) {
        this.id = id;
        this.name = name;
        this.railId = railId;
        this.lng = lng;
        this.lat = lat;
    }

    @Generated(hash = 1480181119)
    public StationEntity() {
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getRailId() {
        return this.railId;
    }

    public void setRailId(long railId) {
        this.railId = railId;
    }

    public String getLng() {
        return this.lng;
    }

    public void setLng(String lng) {
        this.lng = lng;
    }

    public String getLat() {
        return this.lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }
}

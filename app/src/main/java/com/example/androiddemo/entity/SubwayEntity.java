package com.example.androiddemo.entity;

import org.greenrobot.greendao.annotation.Entity;
import org.greenrobot.greendao.annotation.Id;
import org.greenrobot.greendao.annotation.Transient;

import java.util.List;
import org.greenrobot.greendao.annotation.Generated;

@Entity
public class SubwayEntity {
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
}

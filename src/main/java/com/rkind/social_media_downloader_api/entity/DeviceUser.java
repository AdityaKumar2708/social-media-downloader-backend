package com.rkind.social_media_downloader_api.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class DeviceUser {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String deviceId;


    private String plan;


    private int downloadCount;


    private String lastDownloadDate;

    private String subscriptionExpiry;



    public DeviceUser(){

    }



    public Long getId() {
        return id;
    }


    public String getDeviceId() {
        return deviceId;
    }


    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }


    public String getPlan() {
        return plan;
    }


    public void setPlan(String plan) {
        this.plan = plan;
    }


    public int getDownloadCount() {
        return downloadCount;
    }


    public void setDownloadCount(int downloadCount) {
        this.downloadCount = downloadCount;
    }


    public String getLastDownloadDate() {
        return lastDownloadDate;
    }


    public void setLastDownloadDate(String lastDownloadDate) {
        this.lastDownloadDate = lastDownloadDate;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSubscriptionExpiry() {
        return subscriptionExpiry;
    }

    public void setSubscriptionExpiry(String subscriptionExpiry) {
        this.subscriptionExpiry = subscriptionExpiry;
    }
}
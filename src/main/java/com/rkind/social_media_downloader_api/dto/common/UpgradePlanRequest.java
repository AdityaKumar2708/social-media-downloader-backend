package com.rkind.social_media_downloader_api.dto.common;


public class UpgradePlanRequest {


    private String deviceId;

    private String plan;



    public UpgradePlanRequest(){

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

}
package com.rkind.social_media_downloader_api.dto;

import jakarta.validation.constraints.NotBlank;

public class DownloadRequest {

    @NotBlank(message = "URL is required")
    private String url;
    private String type;
    private String quality;
    private String deviceId;

    public DownloadRequest() {
    }

    public DownloadRequest(String url) {
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getQuality() {
        return quality;
    }

    public void setQuality(String quality) {
        this.quality = quality;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }
}
package com.rkind.social_media_downloader_api.dto;

public class DownloadResponse {

    private boolean success;

    private String message;

    private String platform;

    private String title;

    private String thumbnail;

    private String videoUrl;

    private String type;

    private String quality;

    private String extension;


    public DownloadResponse() {
    }


    public DownloadResponse(
            boolean success,
            String message,
            String platform,
            String title,
            String thumbnail,
            String videoUrl
    ) {

        this.success = success;
        this.message = message;
        this.platform = platform;
        this.title = title;
        this.thumbnail = thumbnail;
        this.videoUrl = videoUrl;

    }


    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }


    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = thumbnail;
    }


    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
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


    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }
}
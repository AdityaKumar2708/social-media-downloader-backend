package com.rkind.social_media_downloader_api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class YtDlpResult {

    private String id;
    private String title;
    private String thumbnail;
    private String webpage_url;
    private String uploader;
    private Double duration;

    private String url;

    private List<Format> formats;

    private List<Format> requested_formats;

    private String directUrl;


    public YtDlpResult() {
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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


    public String getWebpage_url() {
        return webpage_url;
    }

    public void setWebpage_url(String webpage_url) {
        this.webpage_url = webpage_url;
    }


    public String getUploader() {
        return uploader;
    }

    public void setUploader(String uploader) {
        this.uploader = uploader;
    }


    public Double getDuration() {
        return duration;
    }

    public void setDuration(Double duration) {
        this.duration = duration;
    }


    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }


    public List<Format> getFormats() {
        return formats;
    }

    public void setFormats(List<Format> formats) {
        this.formats = formats;
    }


    public List<Format> getRequested_formats() {
        return requested_formats;
    }

    public void setRequested_formats(List<Format> requested_formats) {
        this.requested_formats = requested_formats;
    }


    public String getDirectUrl() {
        return directUrl;
    }

    public void setDirectUrl(String directUrl) {
        this.directUrl = directUrl;
    }
}
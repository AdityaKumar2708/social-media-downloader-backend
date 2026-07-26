package com.rkind.social_media_downloader_api.exception;

public class DownloadFailedException extends RuntimeException {

    public DownloadFailedException(String message) {
        super(message);
    }

}
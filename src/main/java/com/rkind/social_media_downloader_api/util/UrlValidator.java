package com.rkind.social_media_downloader_api.util;

import com.rkind.social_media_downloader_api.enums.Platform;

public class UrlValidator {

    private UrlValidator() {
    }

    public static boolean isValid(String url) {

        if (url == null || url.trim().isEmpty()) {
            return false;
        }

        return url.startsWith("http://")
                || url.startsWith("https://");
    }

    public static Platform detectPlatform(String url) {

        if (url == null) {
            return Platform.UNKNOWN;
        }

        url = url.toLowerCase();


        if (url.contains("instagram.com")) {
            return Platform.INSTAGRAM;
        }


        if (url.contains("facebook.com")
                || url.contains("fb.watch")) {

            return Platform.FACEBOOK;
        }


        if (url.contains("youtube.com")
                || url.contains("youtu.be")) {

            return Platform.YOUTUBE;
        }


        return Platform.UNKNOWN;
    }

}
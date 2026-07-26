package com.rkind.social_media_downloader_api.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.File;

@Component
public class DownloadCleanupScheduler {

    @Scheduled(fixedRate = 1800000)
    public void cleanup() {

        File folder = new File("downloads");

        if (!folder.exists()) {
            return;
        }

        File[] files = folder.listFiles();

        if (files == null) {
            return;
        }

        long now = System.currentTimeMillis();

        for (File file : files) {

            long age = now - file.lastModified();

            if (age > 1800000) {
                file.delete();
            }

        }

    }

}
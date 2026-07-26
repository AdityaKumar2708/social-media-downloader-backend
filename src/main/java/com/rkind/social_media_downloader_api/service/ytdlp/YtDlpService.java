package com.rkind.social_media_downloader_api.service.ytdlp;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rkind.social_media_downloader_api.config.YtDlpConfig;
import com.rkind.social_media_downloader_api.dto.YtDlpResult;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import com.rkind.social_media_downloader_api.dto.Format;


@Service
public class YtDlpService {

    private final YtDlpConfig config;
    private final ObjectMapper objectMapper;

    public YtDlpService(YtDlpConfig config, ObjectMapper objectMapper) {
        this.config = config;
        this.objectMapper = objectMapper;
    }

    public YtDlpResult resolve(String url) throws Exception {

        System.out.println("==================================");
        System.out.println("URL             : " + url);
        System.out.println("YT-DLP COMMAND  : " + config.getYtDlpCommand());
        System.out.println("FFMPEG COMMAND  : " + config.getFfmpegCommand());
        System.out.println("==================================");

        ProcessBuilder metadataBuilder = new ProcessBuilder(
                config.getYtDlpCommand(),
                "-J",
                "--no-playlist",
                "--user-agent",
                "Mozilla/5.0",
                url
        );

        System.out.println("COMMAND : " + metadataBuilder.command());

        metadataBuilder.redirectErrorStream(true);

        Process metadataProcess = metadataBuilder.start();

        StringBuilder json = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(metadataProcess.getInputStream()))) {

            String line;

            while ((line = reader.readLine()) != null) {
                json.append(line).append("\n");
            }
        }

        boolean completed = metadataProcess.waitFor(
                30,
                java.util.concurrent.TimeUnit.SECONDS
        );


        if (!completed) {

            metadataProcess.destroyForcibly();

            throw new RuntimeException(
                    "YT-DLP metadata timeout"
            );
        }


        int metadataExit = metadataProcess.exitValue();

        System.out.println("EXIT CODE : " + metadataExit);
        System.out.println("YT-DLP SUCCESS");

        if (metadataExit != 0) {
            throw new RuntimeException(
                    "YT-DLP ERROR:\n" + json
            );
        }

        YtDlpResult result =
                objectMapper.readValue(
                        json.toString(),
                        YtDlpResult.class
                );


        if (result.getUrl() != null &&
                !result.getUrl().isEmpty()) {

            result.setDirectUrl(result.getUrl());

        }


// Instagram requested_formats
        else if (result.getRequested_formats() != null &&
                !result.getRequested_formats().isEmpty()) {


            for (Format format : result.getRequested_formats()) {

                if (format.getUrl() != null) {

                    result.setDirectUrl(format.getUrl());
                    break;

                }
            }

        }


// Normal formats fallback
        else if (result.getFormats() != null &&
                !result.getFormats().isEmpty()) {


            for (Format format : result.getFormats()) {

                if ("mp4".equals(format.getExt())
                        && format.getUrl() != null) {

                    result.setDirectUrl(format.getUrl());
                    break;

                }
            }

        }

        if (result.getDirectUrl() == null) {

            throw new RuntimeException(
                    "Direct video URL not found."
            );

        }

        System.out.println("========== VIDEO DATA ==========");
        System.out.println("TITLE : " + result.getTitle());
        System.out.println("THUMB : " + result.getThumbnail());
        System.out.println("DIRECT URL : " + result.getDirectUrl());
        System.out.println("===============================");

        return result;
    }
}
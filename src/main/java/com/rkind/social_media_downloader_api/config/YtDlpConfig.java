package com.rkind.social_media_downloader_api.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class YtDlpConfig {

    @Value("${ytdlp.command}")
    private String ytDlpCommand;

    @Value("${ffmpeg.command}")
    private String ffmpegCommand;

    public String getYtDlpCommand() {
        return ytDlpCommand;
    }

    public String getFfmpegCommand() {
        return ffmpegCommand;
    }
}
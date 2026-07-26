package com.rkind.social_media_downloader_api.service;

import com.rkind.social_media_downloader_api.dto.DownloadResponse;
import com.rkind.social_media_downloader_api.enums.Platform;
import com.rkind.social_media_downloader_api.service.platform.FacebookService;
import com.rkind.social_media_downloader_api.service.platform.InstagramService;
import com.rkind.social_media_downloader_api.service.platform.YoutubeService;
import com.rkind.social_media_downloader_api.util.UrlValidator;
import org.springframework.stereotype.Service;

@Service
public class DownloadService {

    private final InstagramService instagramService;
    private final FacebookService facebookService;
    private final YoutubeService youtubeService;


    public DownloadService(
            InstagramService instagramService,
            FacebookService facebookService,
            YoutubeService youtubeService
    ) {

        this.instagramService = instagramService;
        this.facebookService = facebookService;
        this.youtubeService = youtubeService;

    }


    public DownloadResponse process(
            String url,
            String type,
            String quality
    ) {


        if (url == null || url.isBlank()) {

            return new DownloadResponse(
                    false,
                    "URL is required.",
                    "",
                    "",
                    "",
                    ""
            );
        }


        Platform platform =
                UrlValidator.detectPlatform(url);


        if (platform == Platform.UNKNOWN) {

            return new DownloadResponse(
                    false,
                    "Unsupported URL.",
                    "",
                    "",
                    "",
                    ""
            );
        }


        try {


            switch (platform) {

                case INSTAGRAM:

                    return instagramService.download(
                            url
                    );


                case FACEBOOK:

                    return facebookService.download(
                            url
                    );


                case YOUTUBE:

                    return youtubeService.download(
                            url
                    );


                default:

                    return new DownloadResponse(
                            false,
                            "Unsupported URL.",
                            "",
                            "",
                            "",
                            ""
                    );
            }


        } catch (Exception exception) {


            exception.printStackTrace();


            return new DownloadResponse(
                    false,
                    exception.getMessage(),
                    platform.name(),
                    "",
                    "",
                    ""
            );

        }
    }
}
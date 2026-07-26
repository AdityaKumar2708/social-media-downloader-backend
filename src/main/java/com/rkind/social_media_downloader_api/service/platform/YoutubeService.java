package com.rkind.social_media_downloader_api.service.platform;

import com.rkind.social_media_downloader_api.dto.DownloadResponse;
import com.rkind.social_media_downloader_api.dto.YtDlpResult;
import com.rkind.social_media_downloader_api.service.ytdlp.YtDlpService;
import org.springframework.stereotype.Service;


@Service
public class YoutubeService {


    private final YtDlpService ytDlpService;


    public YoutubeService(
            YtDlpService ytDlpService
    ) {

        this.ytDlpService = ytDlpService;

    }


    public DownloadResponse download(
            String url
    ) {


        try {


            YtDlpResult result =
                    ytDlpService.resolve(url);



            return new DownloadResponse(

                    true,
                    "YouTube content fetched successfully.",
                    "YouTube",
                    result.getTitle(),
                    result.getThumbnail(),
                    result.getDirectUrl()

            );


        } catch (Exception e) {


            e.printStackTrace();


            return new DownloadResponse(

                    false,
                    e.getMessage(),
                    "YouTube",
                    "",
                    "",
                    ""

            );

        }

    }

}
package com.rkind.social_media_downloader_api.service.platform;

import com.rkind.social_media_downloader_api.dto.DownloadResponse;
import com.rkind.social_media_downloader_api.dto.YtDlpResult;
import com.rkind.social_media_downloader_api.service.ytdlp.YtDlpService;
import org.springframework.stereotype.Service;

@Service
public class FacebookService {

    private final YtDlpService ytDlpService;


    public FacebookService(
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
                    "Facebook content fetched successfully.",
                    "Facebook",
                    result.getTitle(),
                    result.getThumbnail(),
                    result.getDirectUrl()

            );


        } catch (Exception exception) {


            exception.printStackTrace();


            return new DownloadResponse(

                    false,
                    exception.getMessage(),
                    "Facebook",
                    "",
                    "",
                    ""

            );

        }

    }

}
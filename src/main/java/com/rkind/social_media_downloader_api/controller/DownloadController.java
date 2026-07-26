package com.rkind.social_media_downloader_api.controller;

import com.rkind.social_media_downloader_api.constants.ApiConstants;
import com.rkind.social_media_downloader_api.dto.DownloadRequest;
import com.rkind.social_media_downloader_api.dto.DownloadResponse;
import com.rkind.social_media_downloader_api.dto.common.ApiResponse;
import com.rkind.social_media_downloader_api.entity.DeviceUser;
import com.rkind.social_media_downloader_api.service.DeviceUserService;
import com.rkind.social_media_downloader_api.service.DownloadService;
import com.rkind.social_media_downloader_api.service.download.FileDownloadService;
import jakarta.validation.Valid;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;

@RestController
@RequestMapping(ApiConstants.API_BASE)
public class DownloadController {

    private final DownloadService downloadService;
    private final FileDownloadService fileDownloadService;
    private final DeviceUserService deviceUserService;

    public DownloadController(
            DownloadService downloadService,
            FileDownloadService fileDownloadService,
            DeviceUserService deviceUserService
    ) {
        this.downloadService = downloadService;
        this.fileDownloadService = fileDownloadService;
        this.deviceUserService = deviceUserService;
    }

    @PostMapping(ApiConstants.DOWNLOAD)
    public ResponseEntity<ApiResponse<DownloadResponse>> download(
            @Valid @RequestBody DownloadRequest request) {


        DeviceUser user =
                deviceUserService.getOrCreate(
                        request.getDeviceId()
                );


        if(!deviceUserService.canDownload(user)){


            return ResponseEntity.badRequest()
                    .body(
                            ApiResponse.failure(
                                    "Daily download limit reached"
                            )
                    );

        }

        DownloadResponse response =
                downloadService.process(
                        request.getUrl(),
                        request.getType(),
                        request.getQuality()
                );

        if (!response.isSuccess()) {

            return ResponseEntity.badRequest().body(
                    ApiResponse.failure(response.getMessage())
            );

        }

        deviceUserService.increaseDownload(user);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Content fetched successfully.",
                        response
                )
        );

    }

    @GetMapping("/download/file")
    public ResponseEntity<Resource> downloadFile(
            @RequestParam String url,
            @RequestParam String type,
            @RequestParam String quality
    ) {

        File file = fileDownloadService.download(
                url,
                type,
                quality
        );

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + file.getName() + "\""
                )
                .contentLength(file.length())
                .body(new FileSystemResource(file));
    }
}
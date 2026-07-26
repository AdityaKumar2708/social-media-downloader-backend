package com.rkind.social_media_downloader_api.controller;


import com.rkind.social_media_downloader_api.dto.common.DeviceRequest;
import com.rkind.social_media_downloader_api.dto.common.UpgradePlanRequest;
import com.rkind.social_media_downloader_api.entity.DeviceUser;
import com.rkind.social_media_downloader_api.service.DeviceUserService;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/device")
public class DeviceController {


    private final DeviceUserService service;


    public DeviceController(
            DeviceUserService service
    ){

        this.service = service;

    }



    @PostMapping("/register")
    public DeviceUser register(
            @RequestBody DeviceRequest request
    ){

        return service.getOrCreate(
                request.getDeviceId()
        );

    }

    @PutMapping("/upgrade")
    public DeviceUser upgradePlan(
            @RequestBody UpgradePlanRequest request
    ){

        return service.updatePlan(
                request.getDeviceId(),
                request.getPlan()
        );

    }

}
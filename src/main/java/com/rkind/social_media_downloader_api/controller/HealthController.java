package com.rkind.social_media_downloader_api.controller;

import com.rkind.social_media_downloader_api.constants.ApiConstants;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping(ApiConstants.API_BASE + ApiConstants.HEALTH)
    public Map<String, Object> health() {

        Map<String, Object> response = new HashMap<>();

        response.put("success", true);
        response.put("message", "Social Media Downloader API is running.");
        response.put("version", "1.0.0");

        return response;
    }

}
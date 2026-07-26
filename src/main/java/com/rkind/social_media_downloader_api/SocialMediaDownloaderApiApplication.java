package com.rkind.social_media_downloader_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SocialMediaDownloaderApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(SocialMediaDownloaderApiApplication.class, args);
	}

}

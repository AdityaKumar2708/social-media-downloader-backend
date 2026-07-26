package com.rkind.social_media_downloader_api.repository;


import com.rkind.social_media_downloader_api.entity.DeviceUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;


@Repository
public interface DeviceUserRepository
        extends JpaRepository<DeviceUser, Long> {


    Optional<DeviceUser> findByDeviceId(String deviceId);


}
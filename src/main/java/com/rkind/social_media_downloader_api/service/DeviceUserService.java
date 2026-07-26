package com.rkind.social_media_downloader_api.service;


import com.rkind.social_media_downloader_api.entity.DeviceUser;
import com.rkind.social_media_downloader_api.repository.DeviceUserRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
public class DeviceUserService {


    private final DeviceUserRepository repository;


    public DeviceUserService(
            DeviceUserRepository repository
    ){
        this.repository = repository;
    }



    public DeviceUser getOrCreate(
            String deviceId
    ){

        return repository
                .findByDeviceId(deviceId)
                .orElseGet(() -> {


                    DeviceUser user =
                            new DeviceUser();


                    user.setDeviceId(deviceId);

                    user.setPlan("FREE");

                    user.setDownloadCount(0);

                    user.setLastDownloadDate(
                            LocalDate.now().toString()
                    );


                    return repository.save(user);

                });

    }



    public boolean canDownload(
            DeviceUser user
    ){

        checkExpiry(user);


        int limit =
                getLimit(
                        user.getPlan()
                );


        return user.getDownloadCount() < limit;

    }



    public void increaseDownload(
            DeviceUser user
    ){

        user.setDownloadCount(
                user.getDownloadCount()+1
        );


        repository.save(user);

    }




    private int getLimit(
            String plan
    ){

        switch(plan){

            case "BASIC":
                return 10;

            case "PLUS":
                return 25;

            case "PRO":
                return 50;

            default:
                return 5;
        }

    }

    public DeviceUser updatePlan(
            String deviceId,
            String plan
    ){

        DeviceUser user =
                repository.findByDeviceId(deviceId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Device not found"
                                )
                        );


        user.setPlan(plan);


        user.setDownloadCount(0);


        user.setSubscriptionExpiry(
                LocalDate.now()
                        .plusDays(30)
                        .toString()
        );


        return repository.save(user);

    }

    private void checkExpiry(
            DeviceUser user
    ){

        if(user.getSubscriptionExpiry()==null){

            return;

        }


        LocalDate expiry =
                LocalDate.parse(
                        user.getSubscriptionExpiry()
                );


        if(LocalDate.now().isAfter(expiry)){


            user.setPlan("FREE");

            user.setDownloadCount(0);

            user.setSubscriptionExpiry(null);


            repository.save(user);

        }

    }

}
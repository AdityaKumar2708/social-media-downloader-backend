package com.rkind.social_media_downloader_api.service.download;

import com.rkind.social_media_downloader_api.config.YtDlpConfig;
import com.rkind.social_media_downloader_api.exception.DownloadFailedException;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.UUID;

@Service
public class FileDownloadService {


    private final YtDlpConfig config;


    public FileDownloadService(
            YtDlpConfig config
    ) {

        this.config = config;

    }



    public File download(
            String url,
            String type,
            String quality
    ) {


        try {


            File directory =
                    new File("downloads");


            if (!directory.exists()
                    && !directory.mkdirs()) {

                throw new DownloadFailedException(
                        "Unable to create downloads directory."
                );

            }


            String uniqueName =
                    UUID.randomUUID().toString();



            String outputTemplate =
                    "downloads/"
                            + uniqueName
                            + ".%(ext)s";



            String format;


            if ("AUDIO".equalsIgnoreCase(type)) {


                format = "bestaudio";


            } else {


                format =
                        "bestvideo[height<="
                                + quality
                                + "]+bestaudio/best[height<="
                                + quality
                                + "]";

            }



            ProcessBuilder processBuilder;



            if ("AUDIO".equalsIgnoreCase(type)) {


                processBuilder = new ProcessBuilder(

                        config.getYtDlpCommand(),

                        "-f",
                        format,

                        "-x",

                        "--audio-format",
                        "mp3",

                        "--no-playlist",

                        "--user-agent",
                        "Mozilla/5.0",

                        "-o",
                        outputTemplate,

                        url

                );


            } else {


                processBuilder = new ProcessBuilder(

                        config.getYtDlpCommand(),

                        "-f",
                        format,

                        "--merge-output-format",
                        "mp4",

                        "--no-playlist",

                        "--user-agent",
                        "Mozilla/5.0",

                        "-o",
                        outputTemplate,

                        url

                );

            }



            processBuilder.redirectErrorStream(true);



            Process process =
                    processBuilder.start();



            StringBuilder output =
                    new StringBuilder();



            try (
                    BufferedReader reader =
                            new BufferedReader(
                                    new InputStreamReader(
                                            process.getInputStream()
                                    )
                            )
            ) {


                String line;


                while ((line = reader.readLine()) != null) {

                    output.append(line)
                            .append("\n");

                }

            }



            int exitCode =
                    process.waitFor();



            if (exitCode != 0) {


                throw new DownloadFailedException(
                        "yt-dlp failed:\n"
                                + output
                );

            }



            File[] files =
                    directory.listFiles(
                            (dir, name) ->
                                    name.startsWith(uniqueName)
                    );



            if (files == null
                    || files.length == 0) {


                throw new DownloadFailedException(
                        "Downloaded file not found."
                );

            }



            return files[0];



        } catch (Exception exception) {


            throw new DownloadFailedException(
                    exception.getMessage()
            );

        }

    }

}
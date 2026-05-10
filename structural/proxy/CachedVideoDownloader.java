package com.pm.DesignPattrens.structural.proxy;

import java.util.HashMap;
import java.util.Map;

public class CachedVideoDownloader implements VideoDownloader {
    private RealVideoDownloader realVideoDownloader;
    Map<String, String> videoCache;

    public CachedVideoDownloader() {
        this.realVideoDownloader = new RealVideoDownloader();
        this.videoCache = new HashMap<>();
    }

    @Override
    public String downloadVideo(String videoPath) {


        if (videoCache.containsKey(videoPath)) {
            System.out.println("Returning cached video for: " + videoPath);
            return videoCache.get(videoPath);
        }
        System.out.println("Cache miss. Downloading...");
        String video = realVideoDownloader.downloadVideo(videoPath);
        videoCache.put(videoPath, video);
        return video;
    }
}

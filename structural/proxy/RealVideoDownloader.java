package com.pm.DesignPattrens.structural.proxy;

public class RealVideoDownloader
        implements VideoDownloader {

    @Override
    public String downloadVideo(String videoPath) {
        System.out.println("Downloading video from URL: " + videoPath);
        return "Video content from URL: " + videoPath;
    }
}

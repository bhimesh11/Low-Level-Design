package com.pm.DesignPattrens.structural.proxy;

public class proxypatren {

    public static void main(String[] args) {
        VideoDownloader vd = new CachedVideoDownloader();
        System.out.println("User 1 tries to download the video.");
        vd.downloadVideo(("https://video.com/proxy-pattern"));
        System.out.println();
        System.out.println("User 2 tries to download the same video again.");
        vd.downloadVideo("https://video.com/proxy-pattern");
    }
}

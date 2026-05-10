package com.pm.DesignPattrens.structural.bridge;

public class streamingplatform {

    public static void main(String[] args) {
        videoPlayer videoPlayer1 = new WebPlayer(new UltraHDQuality());
        videoPlayer1.play("Bahubali");

        videoPlayer videoPlayer2 = new smartTvPlayer(new k8Quality());
        videoPlayer2.play("RRR");


    }
}

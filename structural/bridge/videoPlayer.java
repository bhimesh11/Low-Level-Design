package com.pm.DesignPattrens.structural.bridge;

abstract class videoPlayer {

    protected VideoQuality videoQuality;

    public videoPlayer(VideoQuality videoQuality)
    {
        this.videoQuality = videoQuality;
    }
    public abstract void play(String title);

}

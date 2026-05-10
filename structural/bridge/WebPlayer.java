package com.pm.DesignPattrens.structural.bridge;

 class WebPlayer extends videoPlayer{
    public WebPlayer(VideoQuality videoQuality) {
       super(videoQuality);
    }
    @Override
    public void play(String title) {
        System.out.println("Web Platform:");
        videoQuality.load(title);
    }
}

class mobilePlayer extends videoPlayer{
     public mobilePlayer(VideoQuality videoQuality)
     {
         super(videoQuality);
     }

    @Override
    public void play(String title) {
        System.out.println("Mobile Platform:");
        videoQuality.load(title);
    }

  }

class smartTvPlayer extends videoPlayer{
public smartTvPlayer(VideoQuality videoQuality)
{
    super(videoQuality);
}
    @Override
    public void play(String title) {
        System.out.println("Mobile Platform:");
        videoQuality.load(title);
    }
}

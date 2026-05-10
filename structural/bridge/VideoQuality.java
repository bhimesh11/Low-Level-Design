package com.pm.DesignPattrens.structural.bridge;

 interface VideoQuality {

    void load(String title);
}

class SDQuality implements VideoQuality {
     public void load(String title) {
         System.out.println("Streaming " + title + " in SD Quality");
     }
}
class HDQuality implements VideoQuality {
    public void load(String title) {
        System.out.println("Streaming " + title + " in HD Quality");
    }
}

class UltraHDQuality implements VideoQuality {
    public void load(String title) {
        System.out.println("Streaming " + title + " in UHD Quality");
    }


}
class k8Quality implements VideoQuality {
    public void load(String title) {
        System.out.println("Streaming " + title + " in 8k Quality");
    }


}
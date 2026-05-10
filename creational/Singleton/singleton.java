package com.pm.DesignPattrens.creational.Singleton;

 class singleton {
    //making it as static because object will be vrated t the time of loading clas
    //eager
    // private static singleton instance = new singleton();
    private static singleton instance;
    //no other class can make the call
    //reflection cannot create
    private singleton() {
        if (instance != null) {
            throw new RuntimeException("Single Object cannot be created");
        }
        System.out.println("singleton object created");
    }
    //method to maintain singleton dutring serialization
    public Object readResolve() {
        return instance;
    }
    //prevent cloning
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException();
    }
    //1.making it as static
    //double checkling
    //synchronized
    public static singleton getInstance() {
        if (instance == null) {
            synchronized (singleton.class) {
                if (instance == null) {
                    System.out.println("Creating first instance");
                    instance = new singleton();
                }
            }
        }
        System.out.println("Fetching the instance");
        return instance;
    }
}
class singletonPattrenExample
{
    public static void main(String[] args) {
        singleton singleton1 = singleton.getInstance();
        singleton singleton2 = singleton.getInstance();
        System.out.println("Are both instances the same? " + (singleton1 == singleton2)); // Output: Are both instances the same? true
    }
}
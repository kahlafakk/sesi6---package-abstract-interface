package com.laptop;

public class Lenovo implements Laptop {

    private int volume;
    private boolean isPowerOn;

    public Lenovo() {
        this.volume = 50;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("Laptop is ON");
        System.out.println("Lenovo ThinkPad");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("Shutdown process...");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (volume >= MAX_VOL) {
                System.out.println("Volume is FULL");
            } else {
                volume += 10;
                System.out.println("Volume: " + volume);
            }
        } else {
            System.out.println("Nyalakan laptop dulu!");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (volume <= MIN_VOL) {
                System.out.println("Volume = 0%");
            } else {
                volume -= 10;
                System.out.println("Volume: " + volume);
            }
        } else {
            System.out.println("Nyalakan laptop dulu!");
        }
    }
}
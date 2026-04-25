package com.laptop;

public class MacBook implements Laptop {

    private int volume = 50;
    private boolean isPowerOn;

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("MacBook ON");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("MacBook OFF");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            volume += 15;
            System.out.println("Volume MacBook: " + volume);
        } else {
            System.out.println("Nyalakan laptop dulu!");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            volume -= 15;
            System.out.println("Volume MacBook: " + volume);
        } else {
            System.out.println("Nyalakan laptop dulu!");
        }
    }
}
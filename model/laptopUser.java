package model;

import interfaces.laptop;

public class laptopUser {
    private laptop laptop;

    public laptopUser(laptop laptop) {
        this.laptop = laptop;
    }

    public void turnOnLaptop() {
        this.laptop.powerOn();
    }

    public void turnOffLaptop() {
        this.laptop.powerOff();
    }

    public void makeLaptopLouder() {
        this.laptop.volumeUp();
    }

    public void makeLaptopSilence() {
        this.laptop.volumeDown();
    }
}
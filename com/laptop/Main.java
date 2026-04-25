package com.laptop;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Pilih Laptop:");
        System.out.println("1. Lenovo");
        System.out.println("2. Toshiba");
        System.out.println("3. MacBook");
        System.out.print("Masukkan pilihan: ");

        int pilihan = input.nextInt();
        input.nextLine();

        Laptop laptop;

        if (pilihan == 1) {
            laptop = new Lenovo();
        } else if (pilihan == 2) {
            laptop = new Toshiba();
        } else if (pilihan == 3) {
            laptop = new MacBook();
        } else {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        LaptopUser user = new LaptopUser(laptop);

        System.out.println("\n=== DEMO ===");
        user.turnOnLaptop();
        user.makeLaptopLouder();
        user.makeLaptopSilence();
        user.turnOffLaptop();

        System.out.println("\n=== MENU ===");

        String perintah;

        while (true) {
            System.out.print("\nMasukkan perintah (ON/OFF/UP/DOWN/EXIT): ");
            perintah = input.nextLine();

            if (perintah.equalsIgnoreCase("ON")) {
                user.turnOnLaptop();
            } else if (perintah.equalsIgnoreCase("OFF")) {
                user.turnOffLaptop();
            } else if (perintah.equalsIgnoreCase("UP")) {
                user.makeLaptopLouder();
            } else if (perintah.equalsIgnoreCase("DOWN")) {
                user.makeLaptopSilence();
            } else if (perintah.equalsIgnoreCase("EXIT")) {
                System.out.println("Program selesai.");
                break;
            } else {
                System.out.println("Perintah tidak dikenali!");
            }
        }

        input.close();
    }
}
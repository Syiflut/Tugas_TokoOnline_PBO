package com.example.tokoonline;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan berat paket (kg): ");
        double berat = input.nextDouble();

        System.out.println("Masukkan jarak Pengiriman (KM): ");
        double jarak = input.nextDouble();

        System.out.println("/n Pilih Layanan: ");
        System.out.println("1. Reguler");
        System.out.println("2. Express");
        System.out.println("3. Sameday");
        System.out.println("Pilihan (1-3): ");
        int pilihan = input.nextInt();

        //Penerapan Polymorphism
        Pengiriman LayananDipilih = null;

        if (pilihan == 1){
            LayananDipilih = new Reguler(berat, jarak);
        } else if (pilihan == 2) {
            LayananDipilih = new Exprees(berat,jarak);
        } else if (pilihan == 3) {
            LayananDipilih = new Sameday(berat,jarak);
        } else {
            System.out.println(" Pilihan Tidak Valid");
        }
        if (LayananDipilih != null ){
            LayananDipilih.tampilkanRincian();
        }

        input.close();
    }
}

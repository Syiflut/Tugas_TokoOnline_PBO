package com.example.tokoonline;

abstract class Pengiriman {
    protected double berat;
    protected double jarak;
    protected String jenisLayanan;

    public Pengiriman(double berat, double jarak, String jenisLayanan){
        this.berat = berat;
        this.jarak = jarak;
        this.jenisLayanan = jenisLayanan;
    }

    //Method abstract yang harus diimplemantisikan oleh class anak
    public abstract double hitungOngkir();
    public abstract String estimasiPengiriman();

    public void tampilkanRincian(){
        System.out.println("/n---- Ringkasan Pengiriman ----");
        System.out.println("Jenis Layanan   : " + jenisLayanan);
        System.out.println("Berat Paket     : " + berat + "Kg");
        System.out.println("Jarak           : " + jarak + "Km");
        System.out.println("Total Ongkir    : Rp "+ hitungOngkir() );
        System.out.println("Estimasi tiba   : " + estimasiPengiriman());
    }
}

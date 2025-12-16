package com.example.tokoonline;

//Class anak Reguler
class Reguler extends Pengiriman {
    public Reguler(double berat, double jarak) {
        super(berat, jarak, "Reguler");
    }

    @Override
    public double hitungOngkir(){
        return 5000 + (2000 * berat) + (500 * jarak);
    }

    @Override
    public String estimasiPengiriman() {
        return "3-5 Hari";
    }
}

//Class anak Exprees
class Exprees extends Pengiriman{
    public Exprees(double berat, double jarak) {
        super(berat, jarak, "Exprees");
    }

    @Override
    public double hitungOngkir() {
        return 10000 + (3000 * berat) + (800 * jarak);
    }

    @Override
    public String estimasiPengiriman(){
        return "1-2 Hari";
    }
}

//Class anak sameday
class Sameday extends Pengiriman{
    public Sameday(double berat, double jarak){
        super(berat, jarak, "Sameday");
    }

    @Override
    public double hitungOngkir(){
        return 20000 + (4000 * berat) + (1200 * jarak);
    }

    @Override
    public String estimasiPengiriman(){
        return "6-10 Jam";
    }
}

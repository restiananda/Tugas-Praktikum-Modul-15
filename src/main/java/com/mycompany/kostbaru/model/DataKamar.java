package com.mycompany.kostbaru.model;

import java.io.Serializable;

public abstract class DataKamar implements Serializable {

    private static final long serialVersionUID = 1L;

    private int nomor;
    private String penghuni;
    private double harga;

    private static int jumlahKamar = 0;

    public DataKamar(int nomor, String penghuni, double harga) {
        this.nomor = nomor;
        this.penghuni = penghuni;
        this.harga = harga;
        jumlahKamar++;
    }

    public int getNomor() {
        return nomor;
    }

    public String getPenghuni() {
        return penghuni;
    }

    public double getHarga() {
        return harga;
    }

    public static int getJumlahKamar() {
        return jumlahKamar;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public abstract void tampilkanFasilitas();

    public void tampilkanInfo() {
        System.out.println("Kamar: " + nomor);
        System.out.println("Penghuni: " + penghuni);
        System.out.println("Harga: " + harga);
        tampilkanFasilitas();
    }

    public void tampilkanInfo(String tambahan) {
        tampilkanInfo();
        System.out.println(tambahan);
    }
}
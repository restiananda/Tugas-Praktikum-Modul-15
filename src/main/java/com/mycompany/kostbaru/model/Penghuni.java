package com.mycompany.kostbaru.model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Class untuk menyimpan data penghuni kost.
 * Berisi identitas dan informasi penghuni.
 */

public class Penghuni implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String id;
    private final String nama;
    private final String noHp;
    private final String alamat;
    private final String tipeKamar;
    private final LocalDate tanggalMasuk;

    // Constructor lama untuk ModelTest
    public Penghuni(String id, String nama) {
        this(id, nama, "-", "-", "-", null);
    }

    // Constructor lengkap untuk form
    public Penghuni(String id, String nama, String noHp,
                    String alamat, String tipeKamar,
                    LocalDate tanggalMasuk) {

        if (id == null || id.trim().isEmpty()
                || nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "ID dan nama tidak boleh kosong"
            );
        }

        this.id = id;
        this.nama = nama;
        this.noHp = noHp;
        this.alamat = alamat;
        this.tipeKamar = tipeKamar;
        this.tanggalMasuk = tanggalMasuk;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHp() {
        return noHp;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getTipeKamar() {
        return tipeKamar;
    }

    public LocalDate getTanggalMasuk() {
        return tanggalMasuk;
    }

    public void tampilkanInfo() {
        System.out.println("ID: " + id);
        System.out.println("Nama: " + nama);
        System.out.println("Nomor HP: " + noHp);
        System.out.println("Alamat: " + alamat);
        System.out.println("Tipe Kamar: " + tipeKamar);
        System.out.println("Tanggal Masuk: " + tanggalMasuk);
    }
}
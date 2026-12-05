/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kostbaru;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.Serializable;

/**
 *
 * @author resti
 */
public class PengelolaKost implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<DataKamar> daftarKamar;
    private HashMap<String, Penghuni> dataPenghuni;
    private FasilitasKost fasilitas;

    public PengelolaKost() {
        daftarKamar = new ArrayList<>();
        dataPenghuni = new HashMap<>();

        fasilitas = new FasilitasKost(
            "Ruang Laundry",
            "Area belakang kost",
            true
        );
    }

    public void tambahKamar(DataKamar kamar) {
        if (cariKamar(kamar.getNomor()) != null) {
            throw new IllegalArgumentException(
                "Nomor kamar sudah digunakan."
            );
        }

        daftarKamar.add(kamar);
    }

    public DataKamar cariKamar(int nomor) {
        for (DataKamar kamar : daftarKamar) {
            if (kamar.getNomor() == nomor) {
                return kamar;
            }
        }
        return null;
    }

    public ArrayList<DataKamar> getDaftarKamar() {
        return daftarKamar;
    }

    public void tambahPenghuni(Penghuni penghuni) {
        dataPenghuni.put(penghuni.getId(), penghuni);
    }

    public Penghuni cariPenghuni(String id) {
        return dataPenghuni.get(id);
    }

    public HashMap<String, Penghuni> getDataPenghuni() {
        return dataPenghuni;
    }

    public void tampilkanSemuaKamar() {
        System.out.println("\n=== DAFTAR KAMAR ===");

        for (DataKamar kamar : daftarKamar) {
            kamar.tampilkanInfo();
        }

        System.out.println("Jumlah kamar: " + daftarKamar.size());
    }

    public void tampilkanSemuaPenghuni() {
        System.out.println("\n=== DAFTAR PENGHUNI ===");

        for (Penghuni penghuni : dataPenghuni.values()) {
            penghuni.tampilkanInfo();
        }
    }

    public void tampilkanFasilitas() {
        System.out.println("\n=== FASILITAS KOST ===");
        fasilitas.tampilkanFasilitas();
    }
}
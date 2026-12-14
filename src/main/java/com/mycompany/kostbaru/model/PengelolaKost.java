/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kostbaru.model;

import com.mycompany.kostbaru.model.Penghuni;
import com.mycompany.kostbaru.model.FasilitasKost;
import com.mycompany.kostbaru.model.DataKamar;
import java.util.ArrayList;
import java.util.HashMap;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 *
 * @author resti
 */

/**
 * Class untuk menyimpan data penghuni kost.
 * Berisi identitas dan informasi penghuni.
 */
public class PengelolaKost implements Serializable {

    private static final long serialVersionUID = 1L;

    private final ArrayList<DataKamar> daftarKamar;
    private final HashMap<String, Penghuni> dataPenghuni;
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
        if (kamar == null) {
            throw new IllegalArgumentException("Kamar tidak boleh kosong");
        }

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

    public List<DataKamar> getDaftarKamar() {
        return Collections.unmodifiableList(daftarKamar);
    }

    public void tambahPenghuni(Penghuni penghuni) {
        if (penghuni == null) {
            throw new IllegalArgumentException(
                "Penghuni tidak boleh kosong."
            );
        }

        if (dataPenghuni.containsKey(penghuni.getId())) {
            throw new IllegalArgumentException(
                "ID penghuni sudah digunakan."
            );
        }

        dataPenghuni.put(penghuni.getId(), penghuni);
    }

    public Penghuni cariPenghuni(String id) {
        return dataPenghuni.get(id);
    }

    public Map<String, Penghuni> getDataPenghuni() {
        return Collections.unmodifiableMap(dataPenghuni);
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
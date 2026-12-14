package com.mycompany.kostbaru.model;

import java.io.File;

public class ModelTest {

    public static void main(String[] args) {

        PengelolaKost pengelola = new PengelolaKost();

        // Positive Test
        Penghuni p = new Penghuni("P001", "Andi");
        pengelola.tambahPenghuni(p);
        cek(pengelola.cariPenghuni("P001") != null,
                "Positive Test");

        // Negative Test
        boolean dataKosongDitolak = false;
        try {
            new Penghuni("", "");
        } catch (IllegalArgumentException e) {
            dataKosongDitolak = true;
        }
        cek(dataKosongDitolak, "Negative Test");

        // Duplicate ID Test
        boolean duplikatDitolak = false;
        try {
            pengelola.tambahPenghuni(
                    new Penghuni("P001", "Budi"));
        } catch (IllegalArgumentException e) {
            duplikatDitolak = true;
        }
        cek(duplikatDitolak, "Duplicate ID Test");

        // Encapsulation Test
        boolean tidakBisaDiubah = false;
        try {
            pengelola.getDataPenghuni().clear();
        } catch (UnsupportedOperationException e) {
            tidakBisaDiubah = true;
        }
        cek(tidakBisaDiubah, "Encapsulation Test");

        // File I/O Test menggunakan file khusus
        String fileTest = "data_kost_test.ser";

        try {
            PenyimpananKost.simpanData(pengelola, fileTest);

            PengelolaKost hasil =
                    PenyimpananKost.muatData(fileTest);

            cek(hasil != null
                    && hasil.cariPenghuni("P001") != null,
                    "Integration Test File I/O");

        } finally {
            new File(fileTest).delete();
        }

        System.out.println("\nSEMUA PENGUJIAN BERHASIL!");
    }

    private static void cek(boolean kondisi, String namaTest) {
        if (!kondisi) {
            throw new AssertionError(namaTest + " GAGAL");
        }
        System.out.println("[PASS] " + namaTest);
    }
}
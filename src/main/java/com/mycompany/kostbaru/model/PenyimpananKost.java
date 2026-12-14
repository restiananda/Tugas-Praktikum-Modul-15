package com.mycompany.kostbaru.model;

import java.io.*;
import java.time.LocalDateTime;

/**
 * Class untuk menyimpan data penghuni kost.
 * Berisi identitas dan informasi penghuni.
 */

public class PenyimpananKost {

    private static final String FILE_DATA = "data_kost.ser";
    private static final String FILE_LOG = "log_kost.txt";

    public static void catatAktivitas(String aktivitas) {
        catatAktivitas(aktivitas, FILE_LOG);
    }

    public static void catatAktivitas(String aktivitas, String file) {
        try (FileWriter writer = new FileWriter(file, true)) {
            writer.write(LocalDateTime.now() + " | " + aktivitas
                    + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Gagal menulis log: " + e.getMessage());
        }
    }

    public static void bacaAktivitas() {
        try (BufferedReader reader = new BufferedReader(
                new FileReader(FILE_LOG))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                System.out.println(baris);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca log: " + e.getMessage());
        }
    }

    public static void simpanData(PengelolaKost pengelola) {
        simpanData(pengelola, FILE_DATA);
    }

    public static void simpanData(PengelolaKost pengelola, String file) {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(file))) {
            output.writeObject(pengelola);
            
            System.out.println("Data berhasil disimpan.");
        } catch (IOException e) {
            throw new RuntimeException("Gagal menyimpan data", e);
        }
    }

    public static PengelolaKost muatData() {
        return muatData(FILE_DATA);
    }

    public static PengelolaKost muatData(String file) {
        
        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {
            return (PengelolaKost) input.readObject();
            
        } catch (FileNotFoundException e) {
            return null;
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Gagal memuat data", e);
        }
    }
}
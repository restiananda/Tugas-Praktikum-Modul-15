package com.mycompany.kostbaru.controller;

import com.mycompany.kostbaru.model.Penghuni;
import com.mycompany.kostbaru.model.PengelolaKost;
import com.mycompany.kostbaru.model.PenyimpananKost;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.Optional;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.event.ActionEvent;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;

public class FormInputController implements Initializable {

    private static final String PESAN_KOSONG =
            "Semua data wajib diisi!";
    private static final String JUDUL_DIALOG =
            "Informasi";
    private static final String JUDUL_VALIDASI =
            "Validasi";

    @FXML private TextField txtNama;
    @FXML private TextField txtNoHp;
    @FXML private TextArea txtAlamat;
    @FXML private ComboBox<String> cbTipeKamar;
    @FXML private DatePicker dpTanggal;
    @FXML private CheckBox chkSetuju;
    @FXML private Label lblStatus;

    private PengelolaKost pengelola;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cbTipeKamar.getItems().addAll(
            "Kamar Putra",
            "Kamar Putri",
            "Kamar VIP"
        );

        pengelola = PenyimpananKost.muatData();

        if (pengelola == null) {
            pengelola = new PengelolaKost();
        }

        lblStatus.setText("Silakan isi formulir penghuni kost.");
    }

    @FXML
    private void handleSimpan(ActionEvent event) {

        if (!validasiInput()) {
            return;
        }

        String nama = txtNama.getText().trim();
        String noHp = txtNoHp.getText().trim();
        String alamat = txtAlamat.getText().trim();

        Alert konfirmasi = new Alert(Alert.AlertType.CONFIRMATION);
        konfirmasi.setTitle("Konfirmasi");
        konfirmasi.setHeaderText("Simpan Data Penghuni?");
        konfirmasi.setContentText(
            "Nama: " + nama +
            "\nNomor HP: " + noHp +
            "\nAlamat: " + alamat +
            "\nTipe Kamar: " + cbTipeKamar.getValue() +
            "\nTanggal Masuk: " + dpTanggal.getValue()
        );

        Optional<ButtonType> hasil = konfirmasi.showAndWait();

        if (hasil.isPresent() && hasil.get() == ButtonType.OK) {
            try {
                String id = "P" + System.currentTimeMillis();

                Penghuni penghuni = new Penghuni(
                    id,
                    nama,
                    noHp,
                    alamat,
                    cbTipeKamar.getValue(),
                    dpTanggal.getValue()
                );

                pengelola.tambahPenghuni(penghuni);

                PenyimpananKost.simpanData(pengelola);
                PenyimpananKost.catatAktivitas(
                    "Menambahkan penghuni: " + nama
                );

                lblStatus.setText(
                    "Data penghuni berhasil diproses. ID: " + id
                );

                tampilkanAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Data penghuni berhasil diproses dan disimpan!"
                );

            } catch (Exception e) {
                tampilkanAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan",
                    e.getMessage()
                );

                lblStatus.setText(
                    "Terjadi kesalahan saat menyimpan data."
                );
            }
        }
    }

    private boolean validasiInput() {

        if (txtNama.getText().trim().isEmpty()) {
            tampilkanAlert(Alert.AlertType.WARNING,
                JUDUL_VALIDASI, "Nama harus diisi!");
            txtNama.requestFocus();
            return false;
        }

        if (!txtNoHp.getText().trim().matches("[0-9]{10,13}")) {
            tampilkanAlert(Alert.AlertType.WARNING,
                JUDUL_VALIDASI, "Nomor HP harus 10-13 digit angka!");
            txtNoHp.requestFocus();
            return false;
        }

        if (txtAlamat.getText().trim().isEmpty()) {
            tampilkanAlert(Alert.AlertType.WARNING,
                JUDUL_VALIDASI, "Alamat harus diisi!");
            txtAlamat.requestFocus();
            return false;
        }

        if (cbTipeKamar.getValue() == null) {
            tampilkanAlert(Alert.AlertType.WARNING,
                JUDUL_VALIDASI, "Silakan pilih tipe kamar!");
            return false;
        }

        if (dpTanggal.getValue() == null) {
            tampilkanAlert(Alert.AlertType.WARNING,
                JUDUL_VALIDASI, "Tanggal masuk harus dipilih!");
            return false;
        }

        if (!chkSetuju.isSelected()) {
            tampilkanAlert(Alert.AlertType.WARNING,
                JUDUL_VALIDASI, PESAN_KOSONG);
            return false;
        }

        return true;
    }

    @FXML
    private void handleReset(ActionEvent event) {
        txtNama.clear();
        txtNoHp.clear();
        txtAlamat.clear();
        cbTipeKamar.setValue(null);
        dpTanggal.setValue(null);
        chkSetuju.setSelected(false);

        lblStatus.setText("Formulir berhasil direset.");
    }

    @FXML
    private void handleCatatan(ActionEvent event) {
        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Catatan Penghuni");
        dialog.setHeaderText("Tambahkan Catatan");
        dialog.setContentText("Masukkan catatan:");

        dialog.showAndWait().ifPresent(catatan -> {
            lblStatus.setText("Catatan: " + catatan);

            PenyimpananKost.catatAktivitas(
                "Catatan penghuni: " + catatan
            );
        });
    }

    private void tampilkanAlert(
        Alert.AlertType tipe,
        String judul,
        String pesan
    ) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
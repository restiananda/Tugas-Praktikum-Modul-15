package com.mycompany.kostbaru;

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
import javafx.scene.control.Button;

public class FormInputController implements Initializable {

    @FXML private TextField txtNama;
    @FXML private TextField txtNoHp;
    @FXML private TextArea txtAlamat;
    @FXML private ComboBox<String> cbTipeKamar;
    @FXML private DatePicker dpTanggal;
    @FXML private CheckBox chkSetuju;
    @FXML private Label lblStatus;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cbTipeKamar.getItems().addAll(
            "Kamar Putra",
            "Kamar Putri",
            "Kamar VIP"
        );

        lblStatus.setText("Silakan isi formulir penghuni kost.");
    }

    @FXML
    private void handleSimpan(ActionEvent event) {

        try {
            String nama = txtNama.getText().trim();
            String noHp = txtNoHp.getText().trim();
            String alamat = txtAlamat.getText().trim();

            if (nama.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING,
                    "Validasi", "Nama harus diisi!");
                txtNama.requestFocus();
                return;
            }

            if (!noHp.matches("[0-9]{10,13}")) {
                tampilkanAlert(Alert.AlertType.WARNING,
                    "Validasi", "Nomor HP harus 10-13 digit angka!");
                txtNoHp.requestFocus();
                return;
            }

            if (alamat.isEmpty()) {
                tampilkanAlert(Alert.AlertType.WARNING,
                    "Validasi", "Alamat harus diisi!");
                txtAlamat.requestFocus();
                return;
            }

            if (cbTipeKamar.getValue() == null) {
                tampilkanAlert(Alert.AlertType.WARNING,
                    "Validasi", "Silakan pilih tipe kamar!");
                return;
            }

            if (dpTanggal.getValue() == null) {
                tampilkanAlert(Alert.AlertType.WARNING,
                    "Validasi", "Tanggal masuk harus dipilih!");
                return;
            }

            if (!chkSetuju.isSelected()) {
                tampilkanAlert(Alert.AlertType.WARNING,
                    "Validasi", "Anda harus menyetujui data!");
                return;
            }

            Button tombol = (Button) event.getSource();
            System.out.println("Tombol diklik: " + tombol.getText());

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

            if (hasil.isPresent() &&
                hasil.get() == ButtonType.OK) {

                lblStatus.setText("Data penghuni berhasil divalidasi!");

                tampilkanAlert(Alert.AlertType.INFORMATION,
                    "Berhasil", "Data penghuni berhasil diproses!");
            }

        } catch (Exception e) {
            tampilkanAlert(Alert.AlertType.ERROR,
                "Kesalahan",
                "Terjadi kesalahan: " + e.getMessage());

            lblStatus.setText("Terjadi kesalahan saat memproses data.");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleReset(ActionEvent event) {

        try {
            txtNama.clear();
            txtNoHp.clear();
            txtAlamat.clear();
            cbTipeKamar.setValue(null);
            dpTanggal.setValue(null);
            chkSetuju.setSelected(false);

            lblStatus.setText("Formulir berhasil direset.");

        } catch (Exception e) {
            tampilkanAlert(Alert.AlertType.ERROR,
                "Kesalahan Reset", e.getMessage());
        }
    }

    @FXML
    private void handleCatatan(ActionEvent event) {

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Catatan Penghuni");
        dialog.setHeaderText("Tambahkan Catatan");
        dialog.setContentText("Masukkan catatan:");

        dialog.showAndWait().ifPresent(catatan -> {
            lblStatus.setText("Catatan: " + catatan);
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
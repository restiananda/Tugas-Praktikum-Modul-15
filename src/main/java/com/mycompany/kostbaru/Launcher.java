
package com.mycompany.kostbaru;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.input.KeyCode;

public class Launcher extends Application {

    private Stage stage;
    private PengelolaKost pengelola;

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;

        stage.setTitle("Sistem Pengelolaan Kost");
        stage.setWidth(1100);
        stage.setHeight(700);
        stage.setMinWidth(900);
        stage.setMinHeight(600);

        pengelola = PenyimpananKost.muatData();

        if (pengelola == null) {
            pengelola = new PengelolaKost();

            pengelola.tambahKamar(new KamarPutraBaru(101, "Andi", 500000, true));
            pengelola.tambahKamar(new KamarPutribaru(202, "Jena", 600000, true));
            pengelola.tambahKamar(new KamarPutraBaru(103, "Satria", 550000, false));
            pengelola.tambahKamar(new KamarVIPBaru(301, "Layla", 1000000, true));
            
            pengelola.tambahPenghuni(new Penghuni("P001", "Andi"));
            pengelola.tambahPenghuni(new Penghuni("P002", "Jena"));
            pengelola.tambahPenghuni(new Penghuni("P003", "Satria"));
        }

        tampilkanLogin();
        stage.show();
    }

    private void tampilkanLogin() {

        Label judul = new Label("SISTEM PENGELOLAAN KOST");

        judul.setStyle("-fx-font-size: 24px;" + "-fx-font-weight: bold;");

        Label labelUser = new Label("Username");
        TextField username = new TextField();
        username.setPromptText("Masukkan username");

        Label labelPassword = new Label("Password");
        PasswordField password = new PasswordField();
        password.setPromptText("Masukkan password");

        Button masuk = new Button("Masuk");
        Button reset = new Button("Reset");

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(15);

        form.add(labelUser, 0, 0);
        form.add(username, 1, 0);

        form.add(labelPassword, 0, 1);
        form.add(password, 1, 1);

        HBox tombol = new HBox(10, masuk, reset);
        tombol.setAlignment(Pos.CENTER);

        VBox root = new VBox(20, judul, form, tombol);

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));

        root.setStyle("-fx-background-color: #eef3f8;");

        masuk.setOnAction(e -> {

            if (username.getText().equals("admin")
                    && password.getText().equals("12345")) {

                tampilkanDashboard();

            } else {
                tampilkanPesan(
                    "Username atau password salah!"
                );
            }
        });

        reset.setOnAction(e -> {
            username.clear();
            password.clear();
        });

        password.setOnAction(e -> masuk.fire());

        Scene scene = new Scene(root, 1100, 700);

        stage.setScene(scene);
        stage.centerOnScreen();
    }


    private void tampilkanDashboard() {

        Label judul = new Label("Dashboard Pengelolaan Kost");

        judul.setStyle("-fx-font-size: 22px;" + "-fx-font-weight: bold;");

        Button dashboard = new Button("Dashboard");
        Button tambah = new Button("Tambah Kamar");
        Button logout = new Button("Logout");

        VBox sidebar = new VBox(15, dashboard, tambah, logout);

        sidebar.setPadding(new Insets(20));

        sidebar.setStyle("-fx-background-color: #dce6f1;");

        HBox navbar = new HBox(judul);
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setPadding(new Insets(20));

        Label nomorLabel = new Label("Nomor Kamar");
        TextField nomor = new TextField();
        nomor.setPromptText("Contoh: 105");

        Label penghuniLabel = new Label("Nama Penghuni");
        TextField namaPenghuni = new TextField();
        namaPenghuni.setPromptText("Nama penghuni");

        Label hargaLabel = new Label("Harga Kost");
        TextField harga = new TextField();
        harga.setPromptText("Contoh: 600000");

        Label jenisLabel = new Label("Jenis Kamar");

        ComboBox<String> jenis = new ComboBox<>();

        jenis.getItems().addAll("Putra", "Putri", "VIP");

        jenis.setPromptText("Pilih jenis kamar");

        GridPane form = new GridPane();

        form.setHgap(10);
        form.setVgap(12);

        form.add(nomorLabel, 0, 0);
        form.add(nomor, 1, 0);

        form.add(penghuniLabel, 0, 1);
        form.add(namaPenghuni, 1, 1);

        form.add(hargaLabel, 0, 2);
        form.add(harga, 1, 2);

        form.add(jenisLabel, 0, 3);
        form.add(jenis, 1, 3);

        TextField pencarian = new TextField();

        pencarian.setPromptText("Cari nomor atau nama penghuni");

        TextArea daftarKamar = new TextArea();

        daftarKamar.setEditable(false);
        daftarKamar.setPrefRowCount(12);

        Button simpanKamar = new Button("Tambah Kamar");
        Button simpanData = new Button("Simpan Data");
        Button muatData = new Button("Muat Data");
        Button lihatPenghuni = new Button("Lihat Penghuni");
        Button lihatFasilitas = new Button("Lihat Fasilitas");

        HBox tombolData = new HBox(10, simpanKamar, simpanData, muatData);

        HBox tombolInformasi = new HBox(10, lihatPenghuni, lihatFasilitas);

        VBox bagianTengah = new VBox(12,
            new Label("FORM DATA KAMAR"), form, tombolData, tombolInformasi,
            new Label("PENCARIAN KAMAR"), pencarian,
            new Label("DAFTAR KAMAR"), daftarKamar);

        bagianTengah.setPadding(new Insets(20));

        BorderPane root = new BorderPane();

        root.setTop(navbar);
        root.setLeft(sidebar);
        root.setCenter(bagianTengah);

        root.setStyle( "-fx-background-color: #f5f7fa;");

        tampilkanDaftarKamar(daftarKamar, "");

        simpanKamar.setOnAction(e -> {

            try {

                if (nomor.getText().isEmpty()
                        || namaPenghuni.getText().isEmpty()
                        || harga.getText().isEmpty()
                        || jenis.getValue() == null) {

                    tampilkanPesan("Semua data harus diisi!");

                    return;
                }

                int nomorKamar = Integer.parseInt(
                    nomor.getText()
                );

                double hargaKamar = Double.parseDouble(
                    harga.getText()
                );

                if (nomorKamar <= 0 || hargaKamar <= 0) {
                    tampilkanPesan("Nomor dan harga harus lebih dari nol!");
                    return;
                }

                if (pengelola.cariKamar(nomorKamar) != null) {
                    tampilkanPesan("Nomor kamar sudah digunakan!");
                    return;
                }

                String nama = namaPenghuni.getText();
                String pilihanJenis = jenis.getValue();

                DataKamar kamarBaru;

                if (pilihanJenis.equals("Putra")) {

                    kamarBaru = new KamarPutraBaru(
                        nomorKamar, nama, hargaKamar, true
                    );

                } else if (pilihanJenis.equals("Putri")) {

                    kamarBaru = new KamarPutribaru(
                        nomorKamar, nama, hargaKamar, true
                    );

                } else {

                    kamarBaru = new KamarVIPBaru(
                        nomorKamar, nama, hargaKamar, true
                    );
                }

                pengelola.tambahKamar(kamarBaru);

                String idPenghuni = "P" + nomorKamar;

                pengelola.tambahPenghuni(
                    new Penghuni(idPenghuni, nama)
                );

                tampilkanDaftarKamar(daftarKamar, "");

                nomor.clear();
                namaPenghuni.clear();
                harga.clear();
                jenis.setValue(null);

                PenyimpananKost.catatAktivitas("Menambahkan kamar " + nomorKamar);

                tampilkanPesan("Data kamar berhasil ditambahkan!");

            } catch (NumberFormatException ex) {

                tampilkanPesan(
                    "Nomor kamar dan harga harus berupa angka!"
                );

            } catch (IllegalArgumentException ex) {

                tampilkanPesan(ex.getMessage());
            }
        });


        simpanData.setOnAction(e -> {

            PenyimpananKost.simpanData(pengelola);

            PenyimpananKost.catatAktivitas(
                "Data kost disimpan melalui JavaFX."
            );

            tampilkanPesan(
                "Proses penyimpanan data selesai. " +
                "Periksa output untuk memastikan berhasil."
            );
        });


        muatData.setOnAction(e -> {

            PengelolaKost dataMuat =
                PenyimpananKost.muatData();

            if (dataMuat != null) {

                pengelola = dataMuat;

                tampilkanDaftarKamar(daftarKamar, "");

                tampilkanPesan(
                    "Data kost berhasil dimuat!"
                );

            } else {

                tampilkanPesan(
                    "Data kost belum tersedia atau gagal dimuat."
                );
            }
        });

        pencarian.setOnKeyReleased(e -> {

            tampilkanDaftarKamar(
                daftarKamar,
                pencarian.getText()
            );
        });


        daftarKamar.setOnMouseClicked(e -> {

            if (e.getClickCount() == 2) {

                tampilkanPesan(
                    "Klik dua kali terdeteksi pada daftar kamar."
                );
            }
        });

        simpanKamar.setOnMouseEntered(e ->
            simpanKamar.setStyle(
                "-fx-background-color: lightblue;")
        );

        simpanKamar.setOnMouseExited(e ->
            simpanKamar.setStyle("")
        );

        lihatPenghuni.setOnAction(e -> {

            StringBuilder hasil = new StringBuilder();

            for (Penghuni p :
                    pengelola.getDataPenghuni().values()) {

                hasil.append("ID: ")
                    .append(p.getId())
                    .append("\nNama: ")
                    .append(p.getNama())
                    .append("\n--------------------\n");
            }

            if (hasil.length() == 0) {
                hasil.append("Belum ada data penghuni.");
            }

            tampilkanPesan(hasil.toString());
        });

        lihatFasilitas.setOnAction(e -> {

            tampilkanPesan(
                "Fasilitas Kost: Ruang Laundry\n" +
                "Lokasi: Area belakang kost\n" +
                "Status: Tersedia"
            );
        });

        dashboard.setOnAction(e ->
            tampilkanDaftarKamar(daftarKamar, "")
        );

        tambah.setOnAction(e ->
            nomor.requestFocus()
        );

        logout.setOnAction(e ->
            tampilkanLogin()
        );


        Scene scene = new Scene(root, 1100, 700);

        scene.setOnKeyPressed(e -> {

            if (e.getCode() == KeyCode.ESCAPE) {

                pencarian.clear();

                tampilkanDaftarKamar(
                    daftarKamar, ""
                );
            }
        });

        stage.setScene(scene);
        stage.centerOnScreen();
    }

    private void tampilkanDaftarKamar(
            TextArea area, String kataKunci) {

        StringBuilder hasil = new StringBuilder();

        hasil.append("DAFTAR KAMAR KOST\n\n");

        int jumlah = 0;

        for (DataKamar kamar :
                pengelola.getDaftarKamar()) {

            String jenisKamar;

            if (kamar instanceof KamarPutraBaru) {
                jenisKamar = "Putra";

            } else if (kamar instanceof KamarPutribaru) {
                jenisKamar = "Putri";

            } else if (kamar instanceof KamarVIPBaru) {
                jenisKamar = "VIP";

            } else {
                jenisKamar = "Lainnya";
            }

            String baris =
                "Nomor: " + kamar.getNomor() +
                " | Penghuni: " + kamar.getPenghuni() +
                " | Harga: Rp" + kamar.getHarga() +
                " | Jenis: " + jenisKamar;

            if (baris.toLowerCase().contains(
                    kataKunci.toLowerCase())) {

                hasil.append(baris).append("\n\n");
                jumlah++;
            }
        }

        hasil.append(
            "Jumlah kamar ditemukan: " + jumlah
        );

        area.setText(hasil.toString());
    }

    private void tampilkanPesan(String pesan) {

        Alert alert = new Alert(
            Alert.AlertType.INFORMATION
        );

        alert.setTitle("Informasi");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
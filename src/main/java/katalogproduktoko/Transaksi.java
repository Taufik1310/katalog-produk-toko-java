/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package katalogproduktoko;

import java.util.ArrayList;
import java.time.LocalDate;
/**
 *
 * @author user
 */

// Class Transaksi → berisi daftar produk yang dibeli (Composition)
public class Transaksi {

    // Atribut private (encapsulation)
    private String idTransaksi;              // ID transaksi
    private LocalDate tanggalTransaksi;       // Tanggal transaksi
    private ArrayList<Produk> daftarProduk;   // List produk yang dibeli (composition)

    // Constructor berparameter
    public Transaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
        this.tanggalTransaksi = LocalDate.now();
        this.daftarProduk = new ArrayList<>(); // objek dibuat di dalam class → composition
    }

    // Method untuk menambahkan produk ke transaksi
    public void tambahProduk(Produk p) {
        daftarProduk.add(p);
    }

    // Getter daftar produk untuk keperluan menampilkan
    public ArrayList<Produk> getDaftarProduk() {
        return daftarProduk;
    }

    // Method tambahan 1 → Menampilkan detail transaksi
    public void tampilkanTransaksi() {
        System.out.println("\n==== DATA TRANSAKSI ====");
        System.out.println("ID Transaksi : " + idTransaksi);
        System.out.println("Tanggal      : " + tanggalTransaksi);

        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada produk yang ditambahkan.");
            return;
        }

        System.out.println("\n=== LIST PRODUK ===");
        for (Produk p : daftarProduk) {
            p.tampilkanInfo();
            System.out.println("---------------------");
        }
    }

    // Method tambahan 2 → Menghitung total harga transaksi
    public double hitungTotal() {
        double total = 0;
        for (Produk p : daftarProduk) {
            total += p.getHarga();
        }
        return total;
    }

    // Method tambahan 3 → Mengecek status transaksi
    public String getStatus() {
        return daftarProduk.isEmpty() ? "Belum ada produk" : "Transaksi Aktif";
    }
}


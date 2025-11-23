/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package katalogproduktoko;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author user
 */

// Class Main → menjalankan aplikasi katalog produk
public class KatalogProdukToko {

    // List produk untuk menyimpan semua data produk
    private static ArrayList<Produk> katalogProduk = new ArrayList<>();

    // List transaksi (opsional bisa banyak transaksi)
    private static ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();

    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int pilihan;

        do {
            // Menu utama aplikasi
            System.out.println("\n=== MENU APLIKASI TOKO ===");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Tampilkan Semua Produk");
            System.out.println("3. Cari Produk");
            System.out.println("4. Ubah Data Produk");
            System.out.println("5. Buat Transaksi");
            System.out.println("6. Cek Status Transaksi");
            System.out.println("7. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // buffer

            switch (pilihan) {
                case 1 -> tambahProduk();
                case 2 -> tampilkanProduk();
                case 3 -> cariProduk();
                case 4 -> ubahProduk();
                case 5 -> buatTransaksi();
                case 6 -> cekStatusTransaksi();
                case 7 -> System.out.println("Program selesai.");
                default -> System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 7);
    }

    // ========================
    // MENU 1: TAMBAH PRODUK
    // ========================
    public static void tambahProduk() {
        System.out.println("\nPilih Jenis Produk:");
        System.out.println("1. Produk Elektronik");
        System.out.println("2. Produk Pakaian");
        System.out.print("Pilihan: ");
        int jenis = input.nextInt(); input.nextLine();

        System.out.print("ID Produk: ");
        String id = input.nextLine();
        System.out.print("Nama Produk: ");
        String nama = input.nextLine();
        System.out.print("Harga: ");
        double harga = input.nextDouble();
        input.nextLine();

        Produk p = null;

        if (jenis == 1) {
            // Input khusus elektronik
            System.out.print("Garansi (tahun): ");
            int garansi = input.nextInt(); input.nextLine();
            System.out.print("Merk: ");
            String merk = input.nextLine();
            System.out.print("Konsumsi Daya (Watt): ");
            int daya = input.nextInt(); input.nextLine();

            p = new ProdukElektronik(id, nama, harga, garansi, merk, daya);

        } else if (jenis == 2) {
            // Input khusus pakaian
            System.out.print("Ukuran: ");
            String ukuran = input.nextLine();
            System.out.print("Bahan: ");
            String bahan = input.nextLine();
            System.out.print("Warna: ");
            String warna = input.nextLine();

            p = new ProdukPakaian(id, nama, harga, ukuran, bahan, warna);
        }

        katalogProduk.add(p);
        System.out.println("Produk berhasil ditambahkan!");
    }

    // ========================
    // MENU 2: TAMPILKAN PRODUK
    // ========================
    public static void tampilkanProduk() {
        if (katalogProduk.isEmpty()) {
            System.out.println("Belum ada produk.");
            return;
        }

        System.out.println("\n=== DAFTAR PRODUK ===");
        for (Produk p : katalogProduk) {
            p.tampilkanInfo();
            System.out.println("Kategori: " + p.getKategori());
            System.out.println("-----------------------------");
        }
    }

    // ========================
    // MENU 3: CARI PRODUK
    // ========================
    public static void cariProduk() {
        System.out.print("Masukkan ID Produk: ");
        String id = input.nextLine();

        for (Produk p : katalogProduk) {
            if (p.getId().equals(id)) {
                System.out.println("Produk ditemukan:");
                p.tampilkanInfo();
                return;
            }
        }
        System.out.println("Produk tidak ditemukan.");
    }

    // ========================
    // MENU 4: UBAH PRODUK
    // ========================
    public static void ubahProduk() {
        System.out.print("Masukkan ID Produk yang ingin diubah: ");
        String id = input.nextLine();

        for (Produk p : katalogProduk) {
            if (p.getId().equals(id)) {
                System.out.print("Nama baru: ");
                p.setNama(input.nextLine());
                System.out.print("Harga baru: ");
                p.setHarga(input.nextDouble());
                input.nextLine();
                System.out.println("Data produk berhasil diubah!");
                return;
            }
        }
        System.out.println("Produk tidak ditemukan.");
    }

    // ========================
    // MENU 5: TRANSAKSI
    // ========================
    public static void buatTransaksi() {
        System.out.print("Masukkan ID Transaksi: ");
        String idTrans = input.nextLine();

        Transaksi t = new Transaksi(idTrans);

        String lagi;
        do {
            System.out.print("Masukkan ID Produk yang dibeli: ");
            String id = input.nextLine();

            Produk ditemukan = null;
            for (Produk p : katalogProduk) {
                if (p.getId().equals(id)) {
                    ditemukan = p;
                    break;
                }
            }

            if (ditemukan != null) {
                t.tambahProduk(ditemukan);
                System.out.println("Produk ditambahkan ke transaksi.");
            } else {
                System.out.println("Produk tidak ditemukan!");
            }

            System.out.print("Tambah produk lain? (y/n): ");
            lagi = input.nextLine();

        } while (lagi.equalsIgnoreCase("y"));

        daftarTransaksi.add(t);

        System.out.println("\n=== Transaksi Berhasil Dibuat ===");
        t.tampilkanTransaksi();
        System.out.println("Total Harga: " + t.hitungTotal());
    }

    // ========================
    // MENU 6: CEK STATUS TRANSAKSI
    // ========================
    public static void cekStatusTransaksi() {
        System.out.print("Masukkan ID Transaksi: ");
        String id = input.nextLine();

        for (Transaksi t : daftarTransaksi) {
            if (t.getStatus().equals("Transaksi Aktif")) {
                System.out.println("Status Transaksi: " + t.getStatus());
                t.tampilkanTransaksi();
                System.out.println("Total: " + t.hitungTotal());
                return;
            }
        }
        System.out.println("Transaksi tidak ditemukan atau kosong.");
    }
}


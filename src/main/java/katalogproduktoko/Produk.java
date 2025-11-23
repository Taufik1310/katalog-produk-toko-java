/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package katalogproduktoko;

/**
 *
 * @author user
 */

// Superclass Produk → kelas dasar untuk semua jenis produk
public class Produk {

    // Atribut private (encapsulation)
    private String id;    // ID unik produk
    private String nama;  // Nama produk
    private double harga; // Harga produk

    // Constructor berparameter untuk menginisialisasi produk
    public Produk(String id, String nama, double harga) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
    }

    // Getter untuk mengambil data (karena atribut private)
    public String getId() { return id; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    // Setter untuk mengubah nilai atribut
    public void setNama(String nama) { this.nama = nama; }
    public void setHarga(double harga) { this.harga = harga; }

    // Method tambahan 1 → menampilkan info dasar produk
    public void tampilkanInfo() {
        System.out.println("ID: " + id + " | Nama: " + nama + " | Harga: " + harga);
    }

    // Method tambahan 2 → kategori default (akan di-override di subclass)
    public String getKategori() {
        return "Produk Umum";
    }
}



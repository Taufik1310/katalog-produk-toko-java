/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package katalogproduktoko;

/**
 *
 * @author user
 */

// Subclass ProdukPakaian → turunan dari Produk
public class ProdukPakaian extends Produk {

    // Atribut tambahan untuk pakaian
    private String ukuran; // Ukuran Pakaian (S, M, L, XL)
    private String bahan;  // Bahan pakaian (katun, polyester, dll)
    private String warna;  // Warna pakaian

    // Constructor berparameter → memanggil constructor superclass
    public ProdukPakaian(String id, String nama, double harga,
                         String ukuran, String bahan, String warna) {
        super(id, nama, harga); // memanggil constructor Produk
        this.ukuran = ukuran;
        this.bahan = bahan;
        this.warna = warna;
    }

    // Getter
    public String getUkuran() { return ukuran; }
    public String getBahan() { return bahan; }
    public String getWarna() { return warna; }

    // Setter
    public void setUkuran(String ukuran) { this.ukuran = ukuran; }
    public void setBahan(String bahan) { this.bahan = bahan; }
    public void setWarna(String warna) { this.warna = warna; }

    // Override method untuk menampilkan info lengkap pakaian
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); // tampilkan info dasar dari Produk
        System.out.println("Ukuran: " + ukuran);
        System.out.println("Bahan : " + bahan);
        System.out.println("Warna : " + warna);
    }

    // Override kategori agar sesuai jenis produk
    @Override
    public String getKategori() {
        return "Pakaian";
    }
}



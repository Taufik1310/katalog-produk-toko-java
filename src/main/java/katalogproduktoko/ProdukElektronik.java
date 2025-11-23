/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package katalogproduktoko;

/**
 *
 * @author user
 */

// Subclass ProdukElektronik → turunan dari Produk
public class ProdukElektronik extends Produk {

    // Atribut tambahan khusus produk elektronik
    private int garansiTahun;  // Garansi dalam tahun
    private String merk;       // Merk produk elektronik
    private int konsumsiDaya;  // Konsumsi listrik dalam Watt

    // Constructor berparameter → menggabungkan constructor superclass & atribut sendiri
    public ProdukElektronik(String id, String nama, double harga,
                            int garansiTahun, String merk, int konsumsiDaya) {
        super(id, nama, harga); // memanggil constructor Produk
        this.garansiTahun = garansiTahun;
        this.merk = merk;
        this.konsumsiDaya = konsumsiDaya;
    }

    // Getter
    public int getGaransiTahun() { return garansiTahun; }
    public String getMerk() { return merk; }
    public int getKonsumsiDaya() { return konsumsiDaya; }

    // Setter
    public void setGaransiTahun(int g) { this.garansiTahun = g; }
    public void setMerk(String merk) { this.merk = merk; }
    public void setKonsumsiDaya(int d) { this.konsumsiDaya = d; }

    // Override method untuk menampilkan info lengkap produk elektronik
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); // tampilkan info dasar dari Produk
        System.out.println("Merk: " + merk);
        System.out.println("Garansi: " + garansiTahun + " Tahun");
        System.out.println("Konsumsi Daya: " + konsumsiDaya + " Watt");
    }

    // Override kategori agar sesuai jenis produk
    @Override
    public String getKategori() {
        return "Elektronik";
    }
}



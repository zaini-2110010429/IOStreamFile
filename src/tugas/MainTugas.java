// Nama : Muhammad Zaini
// NPM  : 2110010429

package tugas;

import java.text.DecimalFormat;

public class MainTugas {
    public static void main(String[] args) {
        String[] kategori = {"Kategori 1: Elektronik", "Kategori 2: Pakaian", "Kategori 3: Makanan"};
        System.out.println("=== KATEGORI TOKO ===");
        for (String k : kategori) {
            System.out.println(k);
        }
        System.out.println("");
        
        Gudang gudangAwal = new Gudang("barang.txt");
        gudangAwal.tambahBarang(new Barang("Laptop Gaming", 7500000, 5));
        gudangAwal.tambahBarang(new Barang("Mouse Wireless", 150000, 25));
        gudangAwal.tambahBarang(new Barang("Keyboard Mechanical", 450000, 10));
        gudangAwal.tambahBarang(new Barang("Monitor 24 Inch", 1800000, 8));
        gudangAwal.tambahBarang(new Barang("Kabel HDMI", 35000, 50));
        
        System.out.println("=== Data pada Gudang Awal ===");
        gudangAwal.tampilkanSemua();
        System.out.printf("Total Nilai Persediaan : Rp %.0f\n", gudangAwal.totalNilai());
        System.out.println();
        
        gudangAwal.simpanKeBerkas();
        System.out.println("-----------------------------------------------");
        
        Gudang gudangBaru = new Gudang("barang.txt");
        gudangBaru.muatDariBerkas();
        
        System.out.println("\n=== Data pada Gudang Baru ===");
        gudangBaru.tampilkanSemua();
        System.out.printf("Total Nilai Persediaan : Rp %.0f\n", gudangBaru.totalNilai());
    }
}

package bagian3.kontak;

public class MainKontak {
    public static void main(String[] args) {
        // Membuat objek pengelola dan mengisinya
        BukuKontak buku = new BukuKontak ("kontak.txt");
        buku.tambahKontak(new Kontak("Andi", "08111111", "andi@gmail.com"));
        buku.tambahKontak(new Kontak("Budi", "08222222", "budi@gmail.com"));
        buku.tambahKontak(new Kontak("Citra", "08333333", "citra@gmail.com"));
        
        buku.simpanKeBerkas();
        System.out.println("\n=== Data Awal ===");
        buku.tampilkanSemua();
        
        System.out.println("\n=== Hasil Pencarian ===");
        buku.cariKontak("Budi");
        buku.cariKontak("Haris"); // ujicoba jika data tidak ada
        
        System.out.println("\n=== Menghapus Kontak ===");
        buku.hapusKontak("Andi");
        
        System.out.println("\n=== Data Setelah di Hapus ===");
        buku.tampilkanSemua();
        System.out.println("Jumlah kontak tersisa : " + buku.jumlahKontak());
    }
}

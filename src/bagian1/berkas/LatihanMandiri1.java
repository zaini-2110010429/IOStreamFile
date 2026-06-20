package bagian1.berkas;

import java.io.File;
import java.io.IOException;

public class LatihanMandiri1 {
    public static void main(String[] args) {
        File laporan = new File ("laporan.txt");
        if (laporan.exists()) {
            System.out.println("Berkas ada, ukuran : " + laporan.length() + " byte");
        } else {
            System.out.println("Berkas laporan.txt tidak ditemukan.");
        }
        
        File folder = new File ("arsip");
        if (folder.mkdir()) {
            System.out.println("Berhasil! Folder 'arsip' berhasil dibuat.");
        } else {
            System.out.println("Gagal membuat folder 'arsip' (mungkin folder sudah ada).");
        }
        
        File sementara = new File ("sementara.txt");
        try {
            sementara.createNewFile();
            System.out.println("Sebelum dihapus, apakah file ada? " + sementara.exists());
            
            sementara.delete();
            System.out.println("Sesudah dihapus, apakah file ada? " + sementara.exists());
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan : " + e.getMessage());
        }
        
    }
}

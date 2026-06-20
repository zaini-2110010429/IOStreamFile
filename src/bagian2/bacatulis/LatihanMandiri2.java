package bagian2.bacatulis;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class LatihanMandiri2 {
    public static void main(String[] args) {
        System.out.println("=== Menulis & Membaca ===");
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat"};
        
        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt"))) {
            for (String h : hari) {
                penulis.println(h);
            }
        } catch (IOException e) {
            System.out.println("Gagal menulis : " + e.getMessage());
        }
        
        bacaDanTampilkan();
        
        System.out.println("\n=== Menambah (Append) ===");
        try (PrintWriter penulis = new PrintWriter(new FileWriter("hari.txt", true))){
            penulis.println("Sabtu");
            penulis.println("Minggu");
        } catch (IOException e) {
            System.out.println("Gagal menambah data : " + e.getMessage());
        }
        bacaDanTampilkan();
        
        System.out.println("\n=== Menghitung Baris ===");
        int jumlahBaris = 0;
        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            while (pembaca.readLine() != null) {
                jumlahBaris++;
            }
            System.out.println("Jumlah baris dalam berkas hari.txt adalah : " + jumlahBaris);
        } catch (IOException e) {
            System.out.println("Gagal membaca : " + e.getMessage());
        }
    }
    
    // Method perbantuan supaya tidak menulis ulang kode baca berkas pada poin menulis, membaca, dan menambah
    private static void bacaDanTampilkan() {
        try (BufferedReader pembaca = new BufferedReader(new FileReader("hari.txt"))) {
            String baris;
            while ((baris = pembaca.readLine()) != null) {
                System.out.println(baris);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca : " + e.getMessage());
        }
    }
}

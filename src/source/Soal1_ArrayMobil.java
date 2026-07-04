package source;

/**
 * UAS Pemrograman 1 - Soal Nomor 1 (Array Java Console)
 * Nama : Galih Prasetyo A
 * NIM  : 241011401295
 * Ketentuan : NIM Ganjil (Point A - Merk Mobil)
 */
public class Soal1_ArrayMobil {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("       UAS PEMROGRAMAN 1 - SOAL NOMOR 1           ");
        System.out.println("==================================================");
        System.out.println("Nama : Galih Prasetyo A");
        System.out.println("NIM  : 241011401295");
        System.out.println("Soal : Array Merk Mobil (NIM Ganjil)");
        System.out.println("==================================================\n");

        // Deklarasi dan inisialisasi array Merk Mobil
        String[] merkMobil = {
            "Avanza",    // Indeks ke-0
            "Xenia",     // Indeks ke-1
            "Pajero",    // Indeks ke-2
            "Outlander", // Indeks ke-3
            "Yaris",     // Indeks ke-4
            "Brio",      // Indeks ke-5
            "Mobilio",   // Indeks ke-6
            "CRV",       // Indeks ke-7
            "Xpander",   // Indeks ke-8
            "Sigra"      // Indeks ke-9
        };

        // Menampilkan seluruh data array beserta indeksnya
        System.out.println("Daftar Seluruh Merk Mobil dalam Array:");
        for (int i = 0; i < merkMobil.length; i++) {
            System.out.println("Indeks ke-" + i + " : " + merkMobil[i]);
        }

        System.out.println("\n--------------------------------------------------");
        System.out.println("Tampilan Data Sesuai Instruksi Soal:");
        System.out.println("--------------------------------------------------");
        
        // Menampilkan data untuk indeks ke-3, ke-5, dan ke-8
        System.out.println("Data pada Indeks ke-3 : " + merkMobil[3]);
        System.out.println("Data pada Indeks ke-5 : " + merkMobil[5]);
        System.out.println("Data pada Indeks ke-8 : " + merkMobil[8]);
        System.out.println("==================================================");
    }
}

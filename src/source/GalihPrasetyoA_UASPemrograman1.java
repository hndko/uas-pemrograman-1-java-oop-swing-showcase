package source;

import java.util.Scanner;

/**
 * UAS Pemrograman 1 - Menu Utama
 * Nama : Galih Prasetyo A
 * NIM  : 241011401295
 */
public class GalihPrasetyoA_UASPemrograman1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan = 0;

        do {
            System.out.println("\n==================================================");
            System.out.println("     TUGAS UAS PEMROGRAMAN 1 - MENU UTAMA         ");
            System.out.println("==================================================");
            System.out.println("Nama : Galih Prasetyo A");
            System.out.println("NIM  : 241011401295");
            System.out.println("--------------------------------------------------");
            System.out.println("Pilihan Program yang Ingin Dijalankan:");
            System.out.println("1. Soal No. 1 - Array Merk Mobil (NIM Ganjil)");
            System.out.println("2. Soal No. 2 - Konsep Inheritance (Pewarisan)");
            System.out.println("3. Soal No. 3 - Kalkulator Berbasis GUI (JFrame)");
            System.out.println("0. Keluar");
            System.out.println("==================================================");
            System.out.print("Masukkan pilihan Anda [0-3]: ");

            try {
                pilihan = Integer.parseInt(scanner.nextLine().trim());
                System.out.println();

                switch (pilihan) {
                    case 1:
                        Soal1_ArrayMobil.main(args);
                        break;
                    case 2:
                        Soal2_Inheritance.main(args);
                        break;
                    case 3:
                        System.out.println("Membuka aplikasi Kalkulator GUI...");
                        java.awt.EventQueue.invokeLater(new Runnable() {
                            public void run() {
                                new Soal3_KalkulatorGUI().setVisible(true);
                            }
                        });
                        break;
                    case 0:
                        System.out.println("Terima kasih! Program selesai.");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid! Silakan masukkan angka 0 sampai 3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nInput tidak valid! Harap masukkan angka bulat.");
            }

        } while (pilihan != 0);

        scanner.close();
    }
}

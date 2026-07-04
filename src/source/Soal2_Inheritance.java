package source;

/**
 * UAS Pemrograman 1 - Soal Nomor 2 (Inheritance / Pewarisan OOP)
 * Nama : Galih Prasetyo A
 * NIM  : 241011401295
 */

// Superclass (Kelas Induk)
class Kendaraan {
    protected String merk;
    protected int tahunProduksi;
    protected double harga;

    public Kendaraan(String merk, int tahunProduksi, double harga) {
        this.merk = merk;
        this.tahunProduksi = tahunProduksi;
        this.harga = harga;
    }

    public void tampilkanInfo() {
        System.out.println("Merk Kendaraan : " + merk);
        System.out.println("Tahun Produksi : " + tahunProduksi);
        System.out.printf("Harga          : Rp %,.2f\n", harga);
    }
}

// Subclass (Kelas Anak yang mewarisi dari Kendaraan)
class Mobil extends Kendaraan {
    private int jumlahPintu;
    private String jenisBahanBakar;

    public Mobil(String merk, int tahunProduksi, double harga, int jumlahPintu, String jenisBahanBakar) {
        // Memanggil konstruktor dari superclass (Kendaraan)
        super(merk, tahunProduksi, harga);
        this.jumlahPintu = jumlahPintu;
        this.jenisBahanBakar = jenisBahanBakar;
    }

    // Method overriding dari superclass
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jumlah Pintu   : " + jumlahPintu);
        System.out.println("Bahan Bakar    : " + jenisBahanBakar);
    }
}

public class Soal2_Inheritance {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("       UAS PEMROGRAMAN 1 - SOAL NOMOR 2           ");
        System.out.println("==================================================");
        System.out.println("Nama : Galih Prasetyo A");
        System.out.println("NIM  : 241011401295");
        System.out.println("Konsep : Object Oriented Programming (Inheritance)");
        System.out.println("==================================================\n");

        // Membuat objek Mobil (Subclass dari Kendaraan)
        System.out.println(">>> Data Mobil 1 (SUV):");
        Mobil mobil1 = new Mobil("Mitsubishi Pajero Sport", 2023, 580000000.0, 5, "Diesel");
        mobil1.tampilkanInfo();

        System.out.println("\n>>> Data Mobil 2 (Hatchback):");
        Mobil mobil2 = new Mobil("Honda Brio RS", 2024, 240000000.0, 5, "Bensin");
        mobil2.tampilkanInfo();

        System.out.println("\n==================================================");
    }
}

# 🎓 UAS Pemrograman 1 - Aplikasi Kompilasi Array, OOP, & Kalkulator GUI

Aplikasi terintegrasi berbasis Java Console dan GUI Swing yang dikembangkan untuk memenuhi tugas Ujian Akhir Semester (UAS) mata kuliah Pemrograman 1.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Java%20Swing-GUI-blue?style=for-the-badge)
![Apache Ant](https://img.shields.io/badge/Apache%20Ant-Build%20Tool-A81C14?style=for-the-badge)
![NetBeans IDE](https://img.shields.io/badge/Apache%20NetBeans-IDE-1B6AC6?style=for-the-badge)

---

## 📋 Daftar Isi
* [Deskripsi Proyek](#-deskripsi-proyek)
* [Fungsi dan Fitur Utama](#-fungsi-dan-fitur-utama)
* [Prasyarat Sistem](#-prasyarat-sistem)
* [Instalasi Proyek](#-instalasi-proyek)
* [Panduan Penggunaan](#-panduan-penggunaan)
* [Struktur Database & Data](#-struktur-database--data)
* [Peran Pengguna (Role)](#-peran-pengguna-role)
* [Panduan Kontribusi](#-panduan-kontribusi)
* [Lisensi](#-lisensi)

---

## 💡 Deskripsi Proyek
Proyek **UAS Pemrograman 1** ini merupakan gabungan penyelesaian tiga kasus pemrograman dalam satu antarmuka menu utama yang interaktif. Proyek ini bertujuan untuk mendemonstrasikan pemahaman praktis mengenai logika pemrograman modular, struktur data koleksi sederhana, paradigma Pemrograman Berorientasi Objek (OOP), dan pengembangan antarmuka grafis desktop (GUI).

* **Masalah yang Diselesaikan**: Menyediakan modul pembelajaran terintegrasi yang menggabungkan aplikasi berbasis teks (Console CLI) dan grafis (Desktop GUI) ke dalam satu alur kendali yang terstruktur, aman dari kesalahan input (*error-proof*), dan ramah pengguna.
* **Pengembang**: Galih Prasetyo A (`241011401295`)

---

## ⚡ Fungsi dan Fitur Utama
* **🎛️ Menu Utama Terpusat (`GalihPrasetyoA_UASPemrograman1`)**:
  * Navigasi interaktif menggunakan input angka konsol (0–3).
  * Dilengkapi *Exception Handling* (`NumberFormatException`) untuk mencegah aplikasi berhenti tiba-tiba (*crash*) saat pengguna memasukkan karakter non-numerik.
* **🚗 Soal 1: Pengelolaan Array Konsol (`Soal1_ArrayMobil`)**:
  * Menyimpan 10 data nama merk mobil ke dalam struktur data Array 1 Dimensi.
  * Menampilkan seluruh isi daftar mobil beserta indeksnya (0 sampai 9).
  * Menampilkan data spesifik sesuai instruksi NIM Ganjil pada indeks ke-3 (`Outlander`), ke-5 (`Brio`), dan ke-8 (`Xpander`).
* **🧬 Soal 2: Konsep Pewarisan OOP (`Soal2_Inheritance`)**:
  * Implementasi paradigma OOP dengan superclass `Kendaraan` dan subclass `Mobil`.
  * Demonstrasi penggunaan *Constructor Chaining* (`super(...)`) dan *Method Overriding* (`@Override`) pada method `tampilkanInfo()`.
  * Menampilkan format laporan detail kendaraan (Merk, Tahun, Harga format Rupiah, Jumlah Pintu, dan Jenis Bahan Bakar).
* **🧮 Soal 3: Kalkulator Aritmatika GUI (`Soal3_KalkulatorGUI`)**:
  * Antarmuka grafis desktop modern berbasis `javax.swing.JFrame`.
  * Mendukung 4 operasi dasar matematika: Penjumlahan (`+`), Pengurangan (`-`), Perkalian (`X`), dan Pembagian (`/`).
  * Dilengkapi penanganan pembagian dengan angka nol (*Division by Zero Alert*) serta validasi input numerik menggunakan *Pop-up Dialog* (`JOptionPane`).

---

## 🛠️ Prasyarat Sistem
Pastikan sistem komputer Anda telah memasang perangkat lunak minimum berikut sebelum menjalankan proyek:

* **Java Development Kit (JDK)**: Versi 8 (JDK 1.8) atau versi yang lebih baru.
* **Apache Ant**: Versi 1.10.x (untuk kompilasi melalui terminal/command line).
* **IDE (Opsional)**: Apache NetBeans IDE (direkomendasikan karena struktur file proyek berbasis NetBeans Ant Project).

---

## ⚙️ Instalasi Proyek
Berikut adalah langkah-langkah instalasi dan kompilasi proyek berbasis perintah terminal (*Command Line Interface*):

1. **Unduh atau Kloning Proyek ke Direktori Lokal**:
   ```bash
   git clone <url-repository-anda>
   cd "Galih Prasetyo A_UAS Pemrograman 1"
   ```

2. **Bersihkan dan Kompilasi Proyek Menggunakan Apache Ant**:
   ```bash
   ant clean build
   ```
   *Perintah ini akan membuat direktori baru bernama `build/classes/` yang berisi file *bytecode* compiled (`.class`).*

3. **Verifikasi Hasil Kompilasi**:
   Pastikan file berkekstensi `.jar` telah terbentuk di dalam folder `dist/` atau kelas terkompilasi tersedia di `build/classes/source/`.

---

## 🚀 Panduan Penggunaan

### 1. Menjalankan Melalui Terminal (CLI)
Anda dapat langsung menjalankan program menu utama menggunakan perintah `java` dengan mengarah ke direktori hasil kompilasi:

```bash
java -cp build/classes source.GalihPrasetyoA_UASPemrograman1
```

Atau menjalankan langsung file biner JAR yang telah diproduksi oleh Ant:

```bash
java -jar dist/Galih_Prasetyo_A_UAS_Pemrograman_1.jar
```

### 2. Contoh Interaksi pada Layar Konsol
Setelah program dijalankan, menu navigasi akan muncul di layar:

```text
==================================================
     TUGAS UAS PEMROGRAMAN 1 - MENU UTAMA         
==================================================
Nama : Galih Prasetyo A
NIM  : 241011401295
--------------------------------------------------
Pilihan Program yang Ingin Dijalankan:
1. Soal No. 1 - Array Merk Mobil (NIM Ganjil)
2. Soal No. 2 - Konsep Inheritance (Pewarisan)
3. Soal No. 3 - Kalkulator Berbasis GUI (JFrame)
0. Keluar
==================================================
Masukkan pilihan Anda [0-3]: 1
```

### 3. Menjalankan Modul Secara Terpisah
Anda juga dapat menjalankan masing-masing kelas secara langsung tanpa melalui menu utama:

```bash
# Menjalankan Soal 1 (Array)
java -cp build/classes source.Soal1_ArrayMobil

# Menjalankan Soal 2 (Inheritance OOP)
java -cp build/classes source.Soal2_Inheritance

# Menjalankan Soal 3 (Kalkulator GUI langsung)
java -cp build/classes source.Soal3_KalkulatorGUI
```

---

## 🗄️ Struktur Database & Data
Proyek ini **tidak membutuhkan server database eksternal** (seperti MySQL, PostgreSQL, atau SQLite). Seluruh pengelolaan data dilakukan secara efisien menggunakan **Struktur Data In-Memory** di dalam runtime memory eksekusi Java:

* **Struktur Array 1 Dimensi**: Data nama merk mobil disimpan dalam variabel tipe array statis `String[] merkMobil` dengan kapasitas 10 elemen indeks (`[0]` hingga `[9]`).
* **Struktur Objek (Heap Memory)**: Data kendaraan pada modul OOP disimpan sebagai instansiasi objek dalam memori heap dengan enkapsulasi atribut (`merk`, `tahunProduksi`, `harga`, `jumlahPintu`, dan `jenisBahanBakar`).
* **Variabel Sementara (Stack Memory)**: Perhitungan nilai pada antarmuka kalkulator GUI diproses secara *real-time* di dalam memori sementara saat pengguna menekan tombol **Hitung**.

---

## 👥 Peran Pengguna (Role)
* **👤 User / Operator**: Memiliki akses penuh untuk berinteraksi dengan menu CLI, melihat keluaran laporan konsol, memasukkan input angka pada kalkulator, dan mengoperasikan keseluruhan fungsi program.

---

## 🤝 Panduan Kontribusi
Kami menyambut kontribusi dari pengembang lain untuk memperbarui maupun menambahkan fitur proyek ini. Silakan ikuti aturan kontribusi berikut:

1. **Fork** repositori proyek ini.
2. Buat *branch* fitur baru Anda menggunakan format deskriptif:
   ```bash
   git checkout -b fitur/PeningkatanKalkulator
   ```
3. Lakukan perubahan kode dan pastikan tetap menjaga kerapian format serta penulisan komentar (*JavaDoc/Code Comments*).
4. Komit perubahan Anda dengan pesan yang jelas:
   ```bash
   git commit -m "feat: menambahkan fitur operasi modulus pada kalkulator GUI"
   ```
5. Unggah ke *branch* repositori Anda:
   ```bash
   git push origin fitur/PeningkatanKalkulator
   ```
6. Buka **Pull Request (PR)** menuju *branch* utama (`main`) beserta penjelasan lengkap mengenai perubahan yang dilakukan.

---

## 📄 Lisensi
Hak Cipta &copy; 2026 **Galih Prasetyo A**.  
Proyek ini dikembangkan untuk kepentingan akademik dan evaluasi Ujian Akhir Semester Mata Kuliah Pemrograman 1 Universitas Pamulang. Diizinkan untuk digunakan sebagai referensi belajar pemrograman Java dengan menyertakan kredit kepada pengembang asli.

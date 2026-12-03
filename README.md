# Sistem Tol Elektronik (E-Toll) — Java

Program aplikasi console berbahasa Java untuk simulasi transaksi gerbang tol elektronik (E-Toll), pengisian saldo, dan rekap data lalu lintas gerbang. Dibuat untuk memenuhi tugas UTS Mata Kuliah Algoritma Pemrograman.

| Keterangan | Detail |
| :--- | :--- |
| **Nama** | Pramudya Adiabari |
| **NIM** | 2609076011 |
| **Kelas** | Ganjil |
| **Program Studi** | Teknik Elektro |
| **Mata Kuliah** | Algoritma Pemrograman |
| **Dosen Pengampu** | Dr. Akhmad Irsyad, S.T., M.Kom |

## Deskripsi Singkat

`SistemEToll.java` menyimulasikan alur kerja dasar pada gardu tol otomatis berbasis menu console. Pengguna memulai sesi dengan saldo awal Rp 150.000 yang otomatis terpotong setiap transaksi berhasil dan dapat diisi ulang melalui menu top-up. Program menerapkan struktur sekuensial, percabangan (`if-else`, `switch-case`), perulangan (`do-while`, `for`, `while`), validasi input numerik, serta fungsi bantu untuk perhitungan tarif dan status saldo.

## Struktur Repositori

```text
2609076011_PramudyaAdiabari_ProjectUTS_SistemEToll/
├── src/
│   └── SistemEToll.java       # Source code utama program Java
├── dokumen/
│   ├── pseudocode.pdf         # Dokumen pseudocode lengkap
│   └── flowchart.png          # Flowchart alur program
└── README.md                  # Dokumentasi repositori
```

## Menu dan Ketentuan Tarif

Program menyediakan 5 pilihan menu utama:
1. **Transaksi Gerbang Tol** — menghitung tarif berdasarkan golongan dan jarak, menerapkan diskon malam 10% (pukul 22.00–05.00), menghitung rata-rata biaya/km, lalu mengecek kecukupan saldo untuk membuka atau menahan palang pintu.
2. **Isi Ulang Saldo (Top-Up)** — menambah saldo (minimal Rp 10.000, batas total saldo Rp 2.000.000, biaya admin Rp 1.500).
3. **Analisis Data Transaksi Gerbang** — mengolah `n` sampel kendaraan (1–100) dengan perulangan `for` untuk menghitung total pendapatan, rata-rata, tarif minimum, maksimum, jumlah kendaraan berat (Golongan II–V), dan kategori kepadatan (`Sepi`, `Normal`, `Padat`).
4. **Informasi Program dan Tarif** — menampilkan daftar tarif golongan I–V dan rumus perhitungan.
5. **Keluar** — menampilkan ringkasan transaksi sesi dan sisa saldo akhir.

| Golongan | Jenis Kendaraan | Tarif Dasar | Tarif / km |
| :---: | :--- | ---: | ---: |
| I | Sedan, Jip, Pick Up, Bus Kecil | Rp 5.000 | Rp 1.000 |
| II | Truk 2 Gandar | Rp 7.500 | Rp 1.500 |
| III | Truk 3 Gandar | Rp 10.000 | Rp 2.000 |
| IV | Truk 4 Gandar | Rp 12.500 | Rp 2.500 |
| V | Truk 5 Gandar atau lebih | Rp 15.000 | Rp 3.000 |

Status saldo kartu dikelompokkan otomatis menjadi **Saldo Kritis** (`< Rp 20.000`), **Saldo Cukup** (`Rp 20.000 – < Rp 100.000`), dan **Saldo Aman** (`>= Rp 100.000`).

## Alur Pseudocode

Pseudocode lengkap tersedia pada berkas [dokumen/pseudocode.pdf](https://www.google.com/search?q=dokumen/pseudocode.pdf). Ringkasan alur utama programnya:

```text
Mulai
  Inisialisasi saldo = 150000, jumlahTransaksi = 0, totalPengeluaran = 0
  Ulangi (do-while)
    Tampilkan menu utama (1-5) dan saldo saat ini
    Baca pilihan (validasi angka bulat 1-5)
    switch (pilihan):
      Case 1 -> Transaksi Gerbang Tol (hitung tarif, diskon malam, cek saldo & palang)
      Case 2 -> Isi Ulang Saldo (validasi nominal & batas maks, tambah saldo)
      Case 3 -> Analisis Gerbang (loop for n kendaraan, hitung statistik & kepadatan)
      Case 4 -> Tampilkan Informasi Program dan Daftar Tarif
      Case 5 -> Tampilkan Ringkasan Sesi dan Pesan Selesai
      Default -> Tampilkan Pesan Kesalahan Input
  Selama pilihan != 5
Selesai
```

## Diagram Alir (Flowchart)
<img width="1009" height="1002" alt="flowchart drawio" src="https://github.com/user-attachments/assets/07a897dc-942e-401d-a43b-032d25d69ad8" />



## Menjalankan Program

Pastikan JDK (minimal Java 11) sudah terpasang, lalu jalankan perintah berikut di terminal:

```bash
cd src
javac SistemEToll.java
java SistemEToll
```

Atau eksekusi langsung dari folder utama repositori:

```bash
java src/SistemEToll.java
```

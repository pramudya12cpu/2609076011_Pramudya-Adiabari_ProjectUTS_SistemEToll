[README.md](https://github.com/user-attachments/files/35812465/README.md)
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

## Algoritma Program

### 1. Inisialisasi dan Menu Utama
1. Mulai program dan siapkan `Scanner` untuk membaca masukan pengguna.
2. Tetapkan konstanta `SALDO_MAKS = 2000000`, `DISKON_MALAM = 0.10`, dan `BIAYA_ADMIN = 1500`.
3. Inisialisasi variabel awal: `saldo = 150000`, `jumlahTransaksi = 0`, `totalPengeluaran = 0`, dan `pilihan = 0`.
4. Jalankan perulangan `do-while` selama `pilihan != 5`:
   - Tampilkan menu utama (1–5) beserta nilai `saldo` dan kategori statusnya dari `cekStatusSaldo(saldo)`.
   - Baca input `pilihan`. Jika bukan angka bulat, tampilkan pesan error lalu ulangi menu.
   - Arahkan proses menggunakan `switch (pilihan)` ke Case 1 sampai Case 5, atau tampilkan pesan error pada blok `default` jika pilihan di luar 1–5.
   - Jika `pilihan != 5`, tampilkan pesan `"Tekan Enter untuk kembali ke menu utama..."` sebelum kembali ke awal perulangan.
5. Tutup `Scanner` dan akhiri program saat pengguna memilih menu 5.

### 2. Algoritma Menu 1 — Transaksi Gerbang Tol
1. Baca `gol` (1–5), `jarak` (`> 0` sampai `1000` km), dan `jam` (0–23). Jika ada input bukan angka atau di luar batas, tampilkan pesan error dan batalkan transaksi.
2. Ambil `tarifDasar = ambilTarifDasar(gol)` dan `tarifKm = ambilTarifPerKm(gol)`.
3. Hitung `tarifKotor = tarifDasar + (jarak * tarifKm)`.
4. Cek waktu transaksi: jika `jam >= 22 || jam <= 5`, hitung `diskon = tarifKotor * DISKON_MALAM`; jika tidak, `diskon = 0`.
5. Hitung `tarifAkhir = tarifKotor - diskon` dan `biayaPerKm = tarifAkhir / jarak`, lalu tampilkan rincian transaksi.
6. Bandingkan `saldo` dengan `tarifAkhir`:
   - Jika `saldo >= tarifAkhir`, kurangi `saldo`, tambah `jumlahTransaksi` dan `totalPengeluaran`, lalu tampilkan status palang **TERBUKA** beserta sisa saldo.
   - Jika saldo kurang, hitung selisih kekurangan dan tampilkan status palang **TETAP TERTUTUP**.

### 3. Algoritma Menu 2 — Isi Ulang Saldo (Top-Up)
1. Tampilkan saldo saat ini dan biaya admin (Rp 1.500), lalu baca `nominal` top-up.
2. Validasi masukan: tolak jika bukan angka, `nominal <= 0`, `nominal < 10000`, atau `saldo + nominal > SALDO_MAKS`.
3. Jika valid, perbarui `saldo = saldo + nominal`, hitung `totalBayar = nominal + BIAYA_ADMIN`, lalu tampilkan bukti top-up dan saldo terbaru.

### 4. Algoritma Menu 3 — Analisis Data Transaksi Gerbang
1. Baca jumlah sampel kendaraan `n` (validasi angka bulat antara 1 sampai 100).
2. Siapkan akumulator `totalPendapatan = 0`, `tarifMin = 0`, `tarifMax = 0`, dan `jumlahBerat = 0`.
3. Ulangi dengan `for (i = 1; i <= n; i++)`:
   - Baca `golSampel` (1–5) dan `jarakSampel` (`> 0` dan `<= 1000`) menggunakan perulangan `while` hingga valid.
   - Hitung `tarifSampel`, tambahkan ke `totalPendapatan`, perbarui `tarifMin` dan `tarifMax`, serta tambah `jumlahBerat` jika `golSampel >= 2`.
4. Hitung `rataRata = totalPendapatan / n` dan tentukan kategori kepadatan gerbang (`Sepi` jika `n < 5`, `Normal` jika `n <= 15`, `Padat` jika `n > 15`).
5. Tampilkan seluruh hasil analisis gerbang.

### 5. Algoritma Menu 4 dan Menu 5
- **Menu 4**: Tampilkan informasi singkat program, tabel tarif Golongan I–V, dan rumus perhitungan.
- **Menu 5**: Tampilkan ringkasan sesi (`jumlahTransaksi`, `totalPengeluaran`, dan `saldo` akhir), lalu keluar dari perulangan utama.

## Alur Pseudocode

Pseudocode lengkap tersedia pada berkas `dokumen/pseudocode.pdf`. Ringkasan alur utamanya:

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
<img width="1009" height="1002" alt="flowchart drawio" src="https://github.com/user-attachments/assets/1de21e4a-16dc-4c73-948a-5d1c12865d8b" />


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

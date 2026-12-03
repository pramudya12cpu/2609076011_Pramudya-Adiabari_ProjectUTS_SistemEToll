import java.util.Scanner;

// Studi Kasus: Sistem Tol Elektronik (E-Toll) Berbasis Menu
public class SistemEToll {

    // Konstanta batas sistem
    static final double SALDO_MAKS = 2000000.0;
    static final double DISKON_MALAM = 0.10; // diskon 10% pukul 22.00 - 05.00
    static final double BIAYA_ADMIN = 1500.0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double saldo = 150000.0; // saldo awal kartu e-toll
        int jumlahTransaksi = 0;
        double totalPengeluaran = 0.0;
        int pilihan = 0;

        do {
            System.out.println("\n==========================================");
            System.out.println("     SISTEM TOL ELEKTRONIK (E-TOLL)       ");
            System.out.println("==========================================");
            System.out.printf("Saldo saat ini : Rp %,.0f (%s)%n", saldo, cekStatusSaldo(saldo));
            System.out.println("------------------------------------------");
            System.out.println("1. Transaksi Gerbang Tol");
            System.out.println("2. Isi Ulang Saldo (Top-Up)");
            System.out.println("3. Analisis Data Transaksi Gerbang");
            System.out.println("4. Informasi Program dan Tarif");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            // Validasi agar input bukan huruf atau karakter lain
            if (!input.hasNextInt()) {
                System.out.println("Error: Pilihan harus berupa angka 1 sampai 5.");
                input.next();
                input.nextLine();
                System.out.print("\nTekan Enter untuk kembali ke menu utama...");
                input.nextLine();
                continue;
            }

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    // Menu 1: Transaksi gerbang tol
                    System.out.println("\n--- Transaksi Gerbang Tol ---");
                    System.out.print("Masukkan golongan kendaraan (1-5): ");
                    if (!input.hasNextInt()) {
                        System.out.println("Error: Golongan harus berupa angka 1 sampai 5.");
                        input.next();
                        input.nextLine();
                        break;
                    }
                    int gol = input.nextInt();
                    input.nextLine();

                    if (gol < 1 || gol > 5) {
                        System.out.println("Error: Golongan tidak valid. Pilih antara 1 sampai 5.");
                        break;
                    }

                    System.out.print("Masukkan jarak tempuh (km): ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Error: Jarak harus berupa angka.");
                        input.next();
                        input.nextLine();
                        break;
                    }
                    double jarak = input.nextDouble();
                    input.nextLine();

                    // Validasi jarak tidak boleh nol atau negatif (mencegah pembagian nol)
                    if (jarak <= 0) {
                        System.out.println("Error: Jarak tempuh harus lebih dari 0 km.");
                        break;
                    }
                    if (jarak > 1000) {
                        System.out.println("Error: Jarak tempuh melebihi batas maksimum (1000 km).");
                        break;
                    }

                    System.out.print("Masukkan jam transaksi (0-23): ");
                    if (!input.hasNextInt()) {
                        System.out.println("Error: Jam harus berupa angka 0 sampai 23.");
                        input.next();
                        input.nextLine();
                        break;
                    }
                    int jam = input.nextInt();
                    input.nextLine();

                    if (jam < 0 || jam > 23) {
                        System.out.println("Error: Jam harus antara 0 sampai 23.");
                        break;
                    }

                    // Hitung tarif tol
                    double tarifDasar = ambilTarifDasar(gol);
                    double tarifKm = ambilTarifPerKm(gol);
                    double tarifKotor = tarifDasar + (jarak * tarifKm);

                    double diskon = 0.0;
                    if (jam >= 22 || jam <= 5) {
                        diskon = tarifKotor * DISKON_MALAM;
                    }

                    double tarifAkhir = tarifKotor - diskon;
                    double biayaPerKm = tarifAkhir / jarak;

                    System.out.println("\n--- Rincian Transaksi ---");
                    System.out.println("Golongan      : Golongan " + gol);
                    System.out.printf("Jarak tempuh  : %.1f km%n", jarak);
                    System.out.printf("Tarif dasar   : Rp %,.0f%n", tarifDasar);
                    System.out.printf("Biaya jarak   : Rp %,.0f%n", jarak * tarifKm);
                    System.out.printf("Diskon malam  : Rp %,.0f%n", diskon);
                    System.out.printf("Total tarif   : Rp %,.0f%n", tarifAkhir);
                    System.out.printf("Rata-rata/km  : Rp %,.0f/km%n", biayaPerKm);

                    // Cek kecukupan saldo dan status palang
                    if (saldo >= tarifAkhir) {
                        saldo = saldo - tarifAkhir;
                        jumlahTransaksi++;
                        totalPengeluaran = totalPengeluaran + tarifAkhir;
                        System.out.println("Status        : Transaksi berhasil, palang pintu TERBUKA.");
                        System.out.printf("Sisa saldo    : Rp %,.0f (%s)%n", saldo, cekStatusSaldo(saldo));
                    } else {
                        double kurang = tarifAkhir - saldo;
                        System.out.println("Status        : Saldo tidak cukup, palang pintu TETAP TERTUTUP.");
                        System.out.printf("Kekurangan    : Rp %,.0f%n", kurang);
                    }
                    break;

                case 2:
                    // Menu 2: Top-Up saldo
                    System.out.println("\n--- Isi Ulang Saldo (Top-Up) ---");
                    System.out.printf("Saldo saat ini : Rp %,.0f%n", saldo);
                    System.out.printf("Biaya admin    : Rp %,.0f%n", BIAYA_ADMIN);
                    System.out.print("Masukkan nominal top-up (Rp, minimal 10000): ");

                    if (!input.hasNextDouble()) {
                        System.out.println("Error: Nominal top-up harus berupa angka.");
                        input.next();
                        input.nextLine();
                        break;
                    }
                    double nominal = input.nextDouble();
                    input.nextLine();

                    if (nominal <= 0) {
                        System.out.println("Error: Nominal top-up tidak boleh nol atau negatif.");
                    } else if (nominal < 10000) {
                        System.out.println("Error: Nominal top-up minimal Rp 10.000.");
                    } else if (saldo + nominal > SALDO_MAKS) {
                        System.out.printf("Error: Saldo melebihi batas maksimum Rp %,.0f.%n", SALDO_MAKS);
                    } else {
                        saldo = saldo + nominal;
                        double totalBayar = nominal + BIAYA_ADMIN;
                        System.out.println("\nTop-up berhasil.");
                        System.out.printf("Nominal masuk : Rp %,.0f%n", nominal);
                        System.out.printf("Total bayar   : Rp %,.0f (termasuk admin)%n", totalBayar);
                        System.out.printf("Saldo baru    : Rp %,.0f (%s)%n", saldo, cekStatusSaldo(saldo));
                    }
                    break;

                case 3:
                    // Menu 3: Analisis beberapa data kendaraan memakai perulangan for
                    System.out.println("\n--- Analisis Data Transaksi Gerbang ---");
                    System.out.print("Masukkan jumlah kendaraan yang dianalisis (1-100): ");

                    if (!input.hasNextInt()) {
                        System.out.println("Error: Jumlah kendaraan harus berupa angka bulat.");
                        input.next();
                        input.nextLine();
                        break;
                    }
                    int n = input.nextInt();
                    input.nextLine();

                    if (n <= 0 || n > 100) {
                        System.out.println("Error: Jumlah kendaraan harus antara 1 sampai 100.");
                        break;
                    }

                    double totalPendapatan = 0.0;
                    double tarifMin = 0.0;
                    double tarifMax = 0.0;
                    int jumlahBerat = 0;

                    for (int i = 1; i <= n; i++) {
                        System.out.println("\nKendaraan ke-" + i + ":");

                        int golSampel = 0;
                        while (true) {
                            System.out.print("  Golongan (1-5)   : ");
                            if (input.hasNextInt()) {
                                golSampel = input.nextInt();
                                input.nextLine();
                                if (golSampel >= 1 && golSampel <= 5) {
                                    break;
                                }
                            } else {
                                input.next();
                                input.nextLine();
                            }
                            System.out.println("  Input tidak valid, masukkan angka 1 sampai 5.");
                        }

                        double jarakSampel = 0.0;
                        while (true) {
                            System.out.print("  Jarak tempuh (km): ");
                            if (input.hasNextDouble()) {
                                jarakSampel = input.nextDouble();
                                input.nextLine();
                                if (jarakSampel > 0 && jarakSampel <= 1000) {
                                    break;
                                }
                            } else {
                                input.next();
                                input.nextLine();
                            }
                            System.out.println("  Input tidak valid, jarak harus > 0 dan <= 1000 km.");
                        }

                        double tarifSampel = ambilTarifDasar(golSampel) + (jarakSampel * ambilTarifPerKm(golSampel));
                        totalPendapatan = totalPendapatan + tarifSampel;

                        if (i == 1) {
                            tarifMin = tarifSampel;
                            tarifMax = tarifSampel;
                        } else {
                            if (tarifSampel < tarifMin) {
                                tarifMin = tarifSampel;
                            }
                            if (tarifSampel > tarifMax) {
                                tarifMax = tarifSampel;
                            }
                        }

                        if (golSampel >= 2) {
                            jumlahBerat++;
                        }
                        System.out.printf("  Tarif kendaraan  : Rp %,.0f%n", tarifSampel);
                    }

                    double rataRata = totalPendapatan / n;
                    String kepadatan;
                    if (n < 5) {
                        kepadatan = "Sepi (1 gardu aktif)";
                    } else if (n <= 15) {
                        kepadatan = "Normal (2 gardu aktif)";
                    } else {
                        kepadatan = "Padat (buka 3 gardu atau lebih)";
                    }

                    System.out.println("\n--- Hasil Analisis Gerbang ---");
                    System.out.println("Jumlah kendaraan : " + n + " kendaraan");
                    System.out.printf("Total pendapatan : Rp %,.0f%n", totalPendapatan);
                    System.out.printf("Rata-rata tarif  : Rp %,.0f%n", rataRata);
                    System.out.printf("Tarif minimum    : Rp %,.0f%n", tarifMin);
                    System.out.printf("Tarif maksimum   : Rp %,.0f%n", tarifMax);
                    System.out.println("Kendaraan berat  : " + jumlahBerat + " kendaraan (Golongan II-V)");
                    System.out.println("Kondisi gerbang  : " + kepadatan);
                    break;

                case 4:
                    // Menu 4: Informasi program dan daftar tarif
                    System.out.println("\n--- Informasi Program dan Daftar Tarif ---");
                    System.out.println("Program simulasi Sistem Tol Elektronik (E-Toll) dengan Java.");
                    System.out.println("Diskon jam malam 10% berlaku pukul 22.00 - 05.00.\n");
                    System.out.println("Golongan | Jenis Kendaraan        | Tarif Dasar | Tarif/km");
                    System.out.println("-----------------------------------------------------------");
                    System.out.println("Gol. I   | Sedan, Jip, Pick Up    | Rp    5.000 | Rp 1.000");
                    System.out.println("Gol. II  | Truk 2 Gandar          | Rp    7.500 | Rp 1.500");
                    System.out.println("Gol. III | Truk 3 Gandar          | Rp   10.000 | Rp 2.000");
                    System.out.println("Gol. IV  | Truk 4 Gandar          | Rp   12.500 | Rp 2.500");
                    System.out.println("Gol. V   | Truk 5 Gandar atau >   | Rp   15.000 | Rp 3.000");
                    System.out.println("-----------------------------------------------------------");
                    System.out.println("Rumus: Tarif Dasar + (Jarak x Tarif/km) - Diskon Malam");
                    break;

                case 5:
                    System.out.println("\n--- Ringkasan Sesi ---");
                    System.out.println("Total transaksi berhasil : " + jumlahTransaksi);
                    System.out.printf("Total biaya tol          : Rp %,.0f%n", totalPengeluaran);
                    System.out.printf("Sisa saldo akhir         : Rp %,.0f%n", saldo);
                    System.out.println("Program selesai. Terima kasih.");
                    break;

                default:
                    System.out.println("Error: Pilihan menu tidak tersedia. Silakan pilih 1 sampai 5.");
                    break;
            }

            if (pilihan != 5) {
                System.out.print("\nTekan Enter untuk kembali ke menu utama...");
                input.nextLine();
            }

        } while (pilihan != 5);

        input.close();
    }

    // Fungsi mengambil tarif dasar berdasarkan golongan kendaraan
    public static double ambilTarifDasar(int gol) {
        if (gol == 1) {
            return 5000.0;
        } else if (gol == 2) {
            return 7500.0;
        } else if (gol == 3) {
            return 10000.0;
        } else if (gol == 4) {
            return 12500.0;
        } else {
            return 15000.0;
        }
    }

    // Fungsi mengambil tarif per kilometer berdasarkan golongan kendaraan
    public static double ambilTarifPerKm(int gol) {
        if (gol == 1) {
            return 1000.0;
        } else if (gol == 2) {
            return 1500.0;
        } else if (gol == 3) {
            return 2000.0;
        } else if (gol == 4) {
            return 2500.0;
        } else {
            return 3000.0;
        }
    }

    // Fungsi menentukan kategori kondisi saldo kartu
    public static String cekStatusSaldo(double saldo) {
        if (saldo < 20000) {
            return "Saldo Kritis";
        } else if (saldo < 100000) {
            return "Saldo Cukup";
        } else {
            return "Saldo Aman";
        }
    }
}

import java.util.Locale;
import java.util.Scanner;


public class AnalisisKapasitasMCB {

    
    static final double TEGANGAN = 220.0;       
    static final double FAKTOR_AMAN = 1.25;     
    static final double BATAS_WASPADA = 80.0;   
    static final int MAKS_ALAT = 20;            
    static final int MAKS_UNIT = 50;            
    static final double MAKS_DAYA = 10000.0;    

    
    static final int[] MCB_STANDAR = {2, 4, 6, 10, 16, 20, 25, 32, 40, 50, 63};


    static final Scanner sc = new Scanner(System.in);

       public static void main(String[] args) {
        int pilihan;

        do {
            tampilkanMenu();
            pilihan = bacaPilihanMenu();

            switch (pilihan) {
                case 1:
                    prosesHitungRekomendasi();
                    jedaKembaliKeMenu();
                    break;
                case 2:
                    prosesAnalisisMCBTerpasang();
                    jedaKembaliKeMenu();
                    break;
                case 3:
                    prosesCekKabel();
                    jedaKembaliKeMenu();
                    break;
                case 4:
                    tampilkanInformasi();
                    jedaKembaliKeMenu();
                    break;
                case 5:
                    System.out.println("\nTerima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("\n[ERROR] Pilihan menu tidak valid. Pilih angka 1 sampai 5.");
                    jedaKembaliKeMenu();
            }
        } while (pilihan != 5);
    }

    
    static void tampilkanMenu() {
        System.out.println();
        System.out.println("==========================================");
        System.out.println("   ANALISIS KAPASITAS MCB INSTALASI RUMAH");
        System.out.println("==========================================");
        System.out.println("1. Hitung arus beban & rekomendasi MCB");
        System.out.println("2. Analisis kondisi MCB terpasang");
        System.out.println("3. Cek kecocokan MCB dengan kabel");
        System.out.println("4. Informasi program");
        System.out.println("5. Keluar");
        System.out.print("Pilih menu: ");
    }

    
    static int bacaPilihanMenu() {
        String teks = bacaBaris().trim();
        try {
            return Integer.parseInt(teks);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void jedaKembaliKeMenu() {
        System.out.print("\nTekan Enter untuk kembali ke menu utama...");
        bacaBaris();
    }

    
    static void prosesHitungRekomendasi() {
        System.out.println("\n--- HITUNG ARUS BEBAN & REKOMENDASI MCB ---");

        int jumlahAlat = bacaInt("Jumlah jenis peralatan listrik (1-" + MAKS_ALAT + "): ", 1, MAKS_ALAT);

        String[] nama = new String[jumlahAlat];
        double[] daya = new double[jumlahAlat];
        int[] unit = new int[jumlahAlat];
        double totalDaya = 0;

       
        for (int i = 0; i < jumlahAlat; i++) {
            System.out.println("\nPeralatan ke-" + (i + 1));
            nama[i] = bacaNama("  Nama peralatan        : ");
            daya[i] = bacaDoubleRentang("  Daya per unit (Watt)  : ", MAKS_DAYA);
            unit[i] = bacaInt("  Jumlah unit (1-" + MAKS_UNIT + ")      : ", 1, MAKS_UNIT);
            totalDaya += daya[i] * unit[i];     
        }

        double cosPhi = bacaCosPhi();

        
        double arus = hitungArus(totalDaya, cosPhi);
        double arusDesain = arus * FAKTOR_AMAN;
        int mcb = pilihMCB(arusDesain);

        
        System.out.println("\n================ HASIL PERHITUNGAN ================");
        System.out.printf(Locale.US, "%-4s %-20s %10s %6s %12s%n", "No", "Peralatan", "Daya (W)", "Unit", "Total (W)");
        for (int i = 0; i < jumlahAlat; i++) {
            System.out.printf(Locale.US, "%-4d %-20s %10.1f %6d %12.1f%n",
                    (i + 1), potong(nama[i], 20), daya[i], unit[i], daya[i] * unit[i]);
        }
        System.out.println("---------------------------------------------------");
        System.out.printf(Locale.US, "Total daya beban        : %.1f W (%.2f kW)%n", totalDaya, totalDaya / 1000);
        System.out.printf(Locale.US, "Tegangan                : %.0f V%n", TEGANGAN);
        System.out.printf(Locale.US, "Faktor daya (cos phi)   : %.2f%n", cosPhi);
        System.out.printf(Locale.US, "Arus beban (I)          : %.2f A%n", arus);
        System.out.printf(Locale.US, "Arus desain (x%.2f)      : %.2f A%n", FAKTOR_AMAN, arusDesain);

        if (mcb == -1) {
            System.out.println("Rekomendasi MCB         : TIDAK TERSEDIA (arus melebihi 63 A)");
            System.out.println("Keterangan              : Beban terlalu besar untuk 1 fasa rumah tangga.");
            System.out.println("                          Kurangi beban atau gunakan instalasi 3 fasa.");
        } else {
            System.out.println("Rekomendasi MCB         : " + mcb + " A");
            System.out.printf(Locale.US, "Kapasitas daya MCB      : %.0f VA%n", mcb * TEGANGAN);
        }
    }

    
    static void prosesAnalisisMCBTerpasang() {
        System.out.println("\n--- ANALISIS KONDISI MCB TERPASANG ---");

        double totalDaya = bacaDoubleRentang("Total daya beban (Watt)      : ", 100000.0);
        double cosPhi = bacaCosPhi();
        double mcb = bacaDoubleRentang("Rating MCB terpasang (A)    : ", 63.0);

        double arus = hitungArus(totalDaya, cosPhi);
        double persen = (arus / mcb) * 100.0;       
        double sisaArus = mcb - arus;

        System.out.println("\n================ HASIL ANALISIS ================");
        System.out.printf(Locale.US, "Arus beban              : %.2f A%n", arus);
        System.out.printf(Locale.US, "Rating MCB terpasang    : %.1f A%n", mcb);
        System.out.printf(Locale.US, "Pembebanan MCB          : %.1f %%%n", persen);

        
        if (persen > 100.0) {
            System.out.println("Status                  : OVERLOAD");
            System.out.printf(Locale.US, "Keterangan              : Arus melebihi rating MCB sebesar %.2f A.%n", -sisaArus);
            System.out.println("                          MCB berpotensi trip. Kurangi beban atau naikkan MCB");
            System.out.println("                          (pastikan kabel mampu menahan arus tersebut).");
        } else if (persen > BATAS_WASPADA) {
            System.out.println("Status                  : WASPADA");
            System.out.println("Keterangan              : Beban di atas 80% rating MCB. Tidak disarankan");
            System.out.println("                          menambah peralatan baru.");
        } else {
            System.out.println("Status                  : AMAN");
            double sisaAman = (BATAS_WASPADA / 100.0 * mcb - arus) * TEGANGAN * cosPhi;
            System.out.printf(Locale.US, "Keterangan              : Beban masih di bawah 80%% rating MCB.%n");
            System.out.printf(Locale.US, "Sisa daya aman tambahan : %.1f W%n", sisaAman);
        }
    }

    
    static void prosesCekKabel() {
        System.out.println("\n--- CEK KECOCOKAN MCB DENGAN KABEL ---");
        System.out.println("Kabel NYM (tembaga, nilai KHA acuan):");
        System.out.println("1. 1,5 mm2  (KHA 18 A)");
        System.out.println("2. 2,5 mm2  (KHA 25 A)");
        System.out.println("3. 4   mm2  (KHA 34 A)");
        System.out.println("4. 6   mm2  (KHA 44 A)");

        int pilihKabel = bacaInt("Pilih ukuran kabel (1-4): ", 1, 4);
        double mcb = bacaDoubleRentang("Rating MCB terpasang (A): ", 63.0);

        double kha;
        String ukuran;

       
        switch (pilihKabel) {
            case 1:
                kha = 18.0;
                ukuran = "1,5 mm2";
                break;
            case 2:
                kha = 25.0;
                ukuran = "2,5 mm2";
                break;
            case 3:
                kha = 34.0;
                ukuran = "4 mm2";
                break;
            default:
                kha = 44.0;
                ukuran = "6 mm2";
        }

        System.out.println("\n================ HASIL PENGECEKAN ================");
        System.out.println("Ukuran kabel            : " + ukuran);
        System.out.printf(Locale.US, "KHA kabel               : %.1f A%n", kha);
        System.out.printf(Locale.US, "Rating MCB              : %.1f A%n", mcb);

        
        if (mcb <= kha) {
            System.out.println("Status                  : COCOK");
            System.out.println("Keterangan              : Rating MCB tidak melebihi KHA kabel, kabel terlindungi.");
        } else {
            System.out.println("Status                  : TIDAK COCOK (BERBAHAYA)");
            System.out.println("Keterangan              : Rating MCB melebihi KHA kabel. Kabel dapat terlalu panas");
            System.out.println("                          sebelum MCB trip (risiko kebakaran).");
            
            if (mcb <= 18.0) {
                System.out.println("Saran                   : Gunakan kabel minimal 1,5 mm2.");
            } else if (mcb <= 25.0) {
                System.out.println("Saran                   : Gunakan kabel minimal 2,5 mm2.");
            } else if (mcb <= 34.0) {
                System.out.println("Saran                   : Gunakan kabel minimal 4 mm2.");
            } else if (mcb <= 44.0) {
                System.out.println("Saran                   : Gunakan kabel minimal 6 mm2.");
            } else {
                System.out.println("Saran                   : Gunakan kabel lebih dari 6 mm2 atau turunkan rating MCB.");
            }
        }
    }

    
    static void tampilkanInformasi() {
        System.out.println("\n--- INFORMASI PROGRAM ---");
        System.out.println("Nama     : Analisis Kapasitas MCB Instalasi Rumah");
        System.out.println("Tujuan   : Membantu menentukan dan menganalisis kapasitas MCB 1 fasa.");
        System.out.println("Rumus    : I = P / (V x cos phi)");
        System.out.println("           Arus desain = I x 1,25");
        System.out.println("           Pembebanan  = I / rating MCB x 100%");
        System.out.printf(Locale.US, "Asumsi   : Tegangan %.0f V, 1 fasa.%n", TEGANGAN);
        System.out.println("Rating MCB standar (A): 2, 4, 6, 10, 16, 20, 25, 32, 40, 50, 63");
        System.out.println("Kriteria : <= 80% AMAN, 80-100% WASPADA, > 100% OVERLOAD");
        System.out.println("Catatan  : Nilai KHA kabel adalah acuan; rujuk PUIL untuk perancangan nyata.");
    }

    
    static double hitungArus(double daya, double cosPhi) {
        return daya / (TEGANGAN * cosPhi);
    }

    
    static int pilihMCB(double arus) {
        for (int i = 0; i < MCB_STANDAR.length; i++) {
            if (MCB_STANDAR[i] >= arus) {
                return MCB_STANDAR[i];
            }
        }
        return -1;
    }

    
    
    static String bacaBaris() {
        if (!sc.hasNextLine()) {
            System.out.println("\nInput berakhir. Program selesai.");
            System.exit(0);
        }
        return sc.nextLine();
    }

    
    static int bacaInt(String prompt, int min, int maks) {
        while (true) {
            System.out.print(prompt);
            String teks = bacaBaris().trim();
            try {
                int nilai = Integer.parseInt(teks);
                if (nilai < min || nilai > maks) {
                    System.out.println("[ERROR] Nilai di luar batas. Masukkan angka " + min + " sampai " + maks + ".");
                } else {
                    return nilai;
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input harus berupa bilangan bulat.");
            }
        }
    }

    
    static double bacaDoubleRentang(String prompt, double maks) {
        while (true) {
            System.out.print(prompt);
            String teks = bacaBaris().trim().replace(',', '.');   
            try {
                double nilai = Double.parseDouble(teks);
                if (Double.isNaN(nilai) || Double.isInfinite(nilai)) {
                    System.out.println("[ERROR] Nilai tidak valid.");
                } else if (nilai < 0) {
                    System.out.println("[ERROR] Nilai tidak boleh negatif.");
                } else if (nilai == 0) {
                    System.out.println("[ERROR] Nilai tidak boleh nol.");
                } else if (nilai > maks) {
                    System.out.printf(Locale.US, "[ERROR] Nilai terlalu besar. Maksimum %.0f.%n", maks);
                } else {
                    return nilai;
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input harus berupa angka.");
            }
        }
    }

    
    static double bacaCosPhi() {
        while (true) {
            System.out.print("Faktor daya cos phi (0,1 - 1)   : ");
            String teks = bacaBaris().trim().replace(',', '.');
            try {
                double nilai = Double.parseDouble(teks);
                if (nilai == 0) {
                    System.out.println("[ERROR] cos phi = 0 menyebabkan pembagian dengan nol.");
                } else if (nilai < 0) {
                    System.out.println("[ERROR] cos phi tidak boleh negatif.");
                } else if (nilai < 0.1 || nilai > 1) {
                    System.out.println("[ERROR] cos phi harus di antara 0,1 dan 1.");
                } else {
                    return nilai;
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input harus berupa angka.");
            }
        }
    }

    
    static String bacaNama(String prompt) {
        while (true) {
            System.out.print(prompt);
            String teks = bacaBaris().trim();
            if (teks.isEmpty()) {
                System.out.println("[ERROR] Nama tidak boleh kosong.");
            } else {
                return teks;
            }
        }
    }

    
    static String potong(String teks, int panjang) {
        if (teks.length() <= panjang) {
            return teks;
        }
        return teks.substring(0, panjang - 1) + ".";
    }
}
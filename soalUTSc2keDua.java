import java.util.Scanner;

public class soalUTSc2keDua{
    public static void main(String[] args) {

        Scanner albani = new Scanner(System.in);

        double jProyek = 0;
        double tPerProyek = 0;
        double bRevisi = 0;
        double bLanggananApkDesain = 0;
        double bInternet = 0;
        double bOperasional = 0;
        double bOnus = 0;
        double totalPkotor;
        double pBiayaPlatform;
        double hasilKotor;
        double pBersihBulanan;
        double pBPlatSetahun;
        boolean dataTersedia = false;

        boolean ulang = true;

        while (ulang) {

            System.out.println("MENU");
            System.out.println("1. Hitung Pendapatan Bersih Per Bulan");
            System.out.println("2. Hitung Pendapatan Bersih Per Tahun");
            System.out.println("3. Tampilkan Total Potongan Platform Setahun");
            System.out.println("4. Keluar Program");
            System.out.print("Pilih menu : ");
            int menu = albani.nextInt();

            switch (menu) {

                case 1:
                System.out.print("1. Jumlah Proyek :");
                jProyek = albani.nextDouble();
                System.out.print("2. Tarif PerProyek :");
                tPerProyek = albani.nextDouble();
                System.out.print("3. Bonus Revisi :");
                bRevisi = albani.nextDouble();
                System.out.print("4. Biaya Langganan Aplikasi Desain :");
                bLanggananApkDesain = albani.nextDouble();
                System.out.print("5. Biaya Internet :");
                bInternet = albani.nextDouble();

                totalPkotor = (jProyek * tPerProyek) + (bRevisi + bLanggananApkDesain + bInternet);
                System.out.println("TOTAL BIAYA KOTOR : " + totalPkotor);

                pBiayaPlatform = totalPkotor * 0.12;
                System.out.println("POTONGAN BIAYA PALTFORM : " + pBiayaPlatform);

                hasilKotor = totalPkotor - pBiayaPlatform;
                System.out.println("HASIL PENDAPATAN KOTOR : " + hasilKotor);

                System.out.println("HITUNG PENDAPATAN BERSIH");
                System.out.print("1. Biaya Operasional:");
                bOperasional = albani.nextDouble();
                System.out.print("2. Bonus:");
                bOnus= albani.nextDouble();
                
                pBersihBulanan = hasilKotor - bOperasional + bOnus;
                System.out.println("PENDAPATAN BERSIH :" + pBersihBulanan);

                    if (pBersihBulanan < bLanggananApkDesain || pBersihBulanan < bInternet) {
                        System.out.println("Peringatan");
                    }
                    dataTersedia = true;
                    break;

                case 2:
                    if (!dataTersedia) {
                        System.out.println("Data belum tersedia.");
                    } else {
                        System.out.println("GAJI PERTAHUN");
                        double gajiTahun = pBersihBulanan * 12;

                        System.out.println("Total Gaji Bersih Setahun: " + gajiTahun);

                        if (gajiTahun < bLanggananApkDesain || gajiTahun < bInternet) {
                            System.out.println("peringatan");
                        }
                    }
                    break;

                case 3:
                    if (!dataTersedia) {
                        System.out.println("data belum dapat dihitung");
                    } else {
                        System.out.println("POTONGAN PLATFORM");
                        pBPlatSetahun = pBiayaPlatform * 12;

                        System.out.println("Total potongan platform setahun: " + pBPlatSetahun);
                    }
                    break;

                case 4:
                    System.out.println("Anda keluar dari program.");
                    ulang = false;
                    continue;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

            System.out.print("Apakah ingin kembali ke menu utama? (y/n): ");
            String jawab = albani.next().toLowerCase();

            if (!jawab.equals("y")) {
                ulang = false;
                System.out.println("Program selesai.");
            }

            System.out.println();
        }

        albani.close();
    }
}
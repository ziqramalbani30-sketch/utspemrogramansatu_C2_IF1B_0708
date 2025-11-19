import java.util.Scanner;

public class soalUTSc2keSatu {
    public static void main(String[] args){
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

            System.out.println("HITUNG PENDAPATAN KOTOR");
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
    }
}


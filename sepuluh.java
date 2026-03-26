/*
nama/no bp : widya putri 2501082011
deskripsi : kelas bus
 */
package thr;
import java.util.Scanner;
public class sepuluh {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int tujuan, kelas, jumlah, harga;
        String namaTujuan, namaKelas;
        long totalHarga, totalBayar;
        double diskon;
        System.out.println("1. jakarta");
        System.out.println("2. yogya");
        System.out.println("3. surabaya");
        System.out.print("pilih tujuan (1-3): ");
        tujuan = input.nextInt();
        System.out.println("1. eksekutif");
        System.out.println("2. bisnis");
        System.out.println("3. ekonomi");
        System.out.print("pilih kelas:");
        kelas = input.nextInt();
        System.out.print("jumlah tiket:");
        jumlah = input.nextInt();
        harga = 0;
        namaTujuan = " ";
        switch (tujuan) {
            case 1: 
            switch (kelas) {
                case 1:
                    harga=70000;
                    break;
                case 2:
                    harga = 40000;
                    break;
                case 3:
                    harga = 10000;
                    break;
                default:
                    break;
            }
                break;
            case 2:
            switch (kelas) {
                case 1:
                    harga = 80000;
                    break;
                case 2:
                    harga = 50000;
                    break;
                case 3:
                    harga = 20000;
                    break;
                default:
                    break;
            }
                break;
            case 3: 
            switch (kelas) {
                case 1:
                    harga = 90000;
                    break;
                case 2:
                    harga = 60000;
                    break;
                case 3:
                    harga = 30000;
                    break;
                default:
                    break;
            }
                break;
            default:
                System.out.println("tidak tersedia");
                return;
        }
        totalHarga =  harga * jumlah;
        diskon = 0;
        if (jumlah >= 4) {
            if ((tujuan == 3 && kelas == 1) || (tujuan == 2 && kelas == 3)) {
                diskon = 0.10 * totalHarga;
            }
        }
        totalBayar = (long) (totalHarga - diskon);
        System.out.println("harga tiket Rp " + harga);
        System.out.println("total harga tiket Rp " + totalHarga);
        System.out.println("diskon Rp " + diskon);
        System.out.println("total bayar Rp " + totalBayar);
        input.close();
    }
}
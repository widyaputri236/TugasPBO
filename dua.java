/*
nama/no bo : widya putri 2501082011
deskripsi : susu bayi
*/
package thr;
import java.util.Scanner;
public class dua {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("pilih merek susu x, y, z: ");
        char merek = input.next().charAt(0);
        int a;
        System.out.print("Masukkan jumlah kotak yang dibeli: ");
        a = input.nextInt();
        double hargaSatuan = 0;
        double totalHarga = 0;
        double diskon = 0;
        double totalBayar = 0;
        switch (merek) {
            case 'x':
                hargaSatuan = 40000;
                totalHarga = a * hargaSatuan;
                if ( a >= 3) {
                    diskon = 0.1 * totalHarga;
                }
                break;
            case 'y':
                hargaSatuan = 50000;
                totalHarga = a * hargaSatuan;
                if ( a > 3) {
                    diskon = 0.12 * totalHarga;
                }
                break;
            case 'z':
                hargaSatuan = 60000;
                totalHarga = a * hargaSatuan;
                if ( a >= 2) {
                    int jumlahDiskon = a - 1;
                    diskon = jumlahDiskon * (0.15 * hargaSatuan);
                }
                break;
            default:
                System.out.println("tidak tersedia");
                return;
        }
        totalBayar = totalHarga - diskon;
        System.out.printf("jumlah belanja:Rp %,.0f\n", totalHarga);
        System.out.printf("diskon:Rp %,.0f\n", diskon);
        System.out.printf("jumlah pembayaran: Rp %,.0f\n", totalBayar);
    }
}



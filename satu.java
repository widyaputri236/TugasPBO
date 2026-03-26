/*
nama/no bo : widya putri 2501082011
deskripsi : jasa ketik dina
*/
package thr;
import java.util.Scanner;
public class satu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int y;
        System.out.print("jumlah halaman yang sudah di ketik:");
        y = input.nextInt();
        int uangDiterima = y * 15000;
        int sisaHalaman = 50 - y;
        int semuaHalaman = sisaHalaman * 15000;
        System.out.println("Uang diterima:" + uangDiterima);
        if (sisaHalaman > 0) {
            System.out.println("sisa halaman: " + sisaHalaman);
            System.out.println("uang jika semua selesai diketik dina: " + semuaHalaman);
        } else {
            System.out.println("Dina mengetik 50 halaman");
        }
    }
}
    



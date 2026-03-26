/*
nama/no bp : widya putri 2501082011
deskripsi : upah lembur karyawan
 */
package thr;
import java.util.Scanner;
public class tujuh {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int x, jamLembur, upahPerJam, totalUpah;
        System.out.print("Masukkan jumlah jam lembur karyawan: ");
        x = input.nextInt();
        if (x > 50) {
            jamLembur = 50;
        } else {
            jamLembur = x;
        }
        if (jamLembur <= 20) {
            upahPerJam = 2000;
        } else {
            upahPerJam = 3000;
        }
        totalUpah = jamLembur * upahPerJam;
        System.out.println("jam lembur: " + jamLembur + " jam");
        System.out.println("upah lembur yang harus dibayarkan Rp " + totalUpah);
    }
}

/*
nama/no bp : widya putri 2501082011
deskripsi : kelipatan 3 dan 4
*/
package thr;
import java.util.Scanner;
public class lima {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int x, y;
        System.out.print("masukan angka awal:");
        x= input.nextInt();
        System.out.print("masukan angka akhir: ");
        y = input.nextInt();
        boolean ketemu = false;
        for (int i = x; i <= y; i++) {
            if (i % 3 == 0 && i % 4 == 0) {
                if (ketemu) {
                    System.out.print(", ");
                }
                System.out.print(i);
                ketemu = true;
            }
        }
        if (!ketemu) {
            System.out.print("tidak ada kelipatan 3 dan 4");
        }
    }
}

/*
nama/no bp : widya putri 2501082011
deskripsi : deret kelipatan 11
*/
package thr;
import java.util.Scanner;
public class tiga{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int x, y;
        double rataRata;
        System.out.print("batas awal:");
        x = input.nextInt();
        System.out.print("batas akhir:");
        y = input.nextInt();
        int jumlahData = 0;
        int totalDeret = 0;
        System.out.println("bilangan kelipatan 11 yang ganjil:");
        for (int i = x; i <= y; i++) {
            if (i % 11 == 0 && i % 2 != 0) {
                System.out.println(i + " ");
                totalDeret += i;
                jumlahData++;
            }
        }
        if (jumlahData > 0) {
            rataRata =totalDeret / jumlahData;
            System.out.println("jumlah deret:"+ totalDeret);
            System.out.println("banyak deret:" + jumlahData);
            System.out.printf("rata rata:%.2f\n", rataRata);
        } else {
            System.out.println("\ntidak tersedia");
        }
    }
}
   

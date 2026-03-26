/*
nama/no bp : widya putri 2501082011
deskripsi : input bilangan genap
*/
package thr;
import java.util.Scanner;
public class empat{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int x;
        while (true) {
            System.out.print("masukan bilangan genap:");
            x = input.nextInt();
            if (x % 2 == 0) {
                int hasil = x + 1;
                System.out.println( + x + " adalah genap.");
                System.out.println("Hasil akhir (" + x + " + 1) = " + hasil);
                break; 
            } else {
                System.out.println(x + " adalah bilangan ganjil\n");
            }
        }
    }
}

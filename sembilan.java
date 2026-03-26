/*
nama/no bp : widya putri 2501082011
deskripsi : piramida angka
 */
package thr;
import java.util.Scanner;
public class sembilan{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n, i , j, k;
        System.out.print("Masukkan ukuran (n): ");
        n = input.nextInt();
        for ( i = 1; i <= n; i++) {
            for ( j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for ( k = n - i + 1; k <= n; k++) {
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }
}

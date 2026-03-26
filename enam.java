/*
nama/no bp : widya putri 2501082011
deskripsi : dies natalis pnp
*/
package thr;
import java.util.Scanner;
public class enam {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int x, y;
        System.out.print("masukan umur pnp");
        x = input.nextInt();
        if (x % 10 == 0) {
            y = x / 10;
            System.out.println("dekade pnp ke " + y);
        } else {
            System.out.println("dies natalis pnp ke " + x);
        }
    }
}
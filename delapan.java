/*
nama/no bp : widya putri 2501082011
deskripsi : program bintang dan silang
 */
package thr;
public class delapan {
    public static void main(String[] args){
        int ukuran = 5; 
        for (int i = 0; i < ukuran; i++) {
            for (int j = 0; j < ukuran; j++) {
                if (i == 0 || i == ukuran - 1 || i == j) {
                    System.out.print("0 ");
                } else {
                    System.out.print("x ");
                }
            }
            System.out.println();
        }
    }
}

import java.util.Scanner;
public class Divisionarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[2][2];
        int[][] b = new int[2][2];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                a[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                b[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                if (b[i][j] != 0) {
                    System.out.print((float)a[i][j] / b[i][j] + " ");
                } else {
                    System.out.print("Error ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}

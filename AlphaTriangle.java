package pattern;

import java.util.Scanner;

public class AlphaTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Printing the pattern using Row (i):");
        for (int i = 1; i <= n; i++) {
            for (int j =1; j <= i; j++){
                System.out.print((char)(i+64)+" " );
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("Printing the pattern using coloumn(l) :");
        for (int k = 1; k <= n; k++) {
            for (int l =1; l <= k; l++){
                System.out.print((char)(l+64)+" " );
            }
            System.out.println();
        }

    }
}

package pattern;

import java.util.Scanner;

public class AlphabetPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println("For the Capital alphabets:");
        for (int i = 1; i <= n; i++){
            for (int j =1; j <= n; j++){
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("For small Alphabets:");
        for (int k = 1; k <= n; k++){
            for (int l =1; l <= n; l++){
                System.out.print((char)(l+96)+" ");
            }
            System.out.println();
        }

    }
}

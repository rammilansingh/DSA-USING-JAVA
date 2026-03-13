package pattern;

import java.util.Scanner;

public class AlphaNumericTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Printing the pattern using Row (i):");
        char ch;
        for (int i = 1; i <= n; i++) {

            for (int j =1; j <= i; j++){
                if (i % 2 != 0){
                    ch =(char) (48+j);
                }
                else{
                    ch = (char)(64+j);
                }
                System.out.print(ch+" " );
            }
            System.out.println();
        }
}
}

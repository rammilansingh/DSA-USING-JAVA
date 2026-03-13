package pattern;

public class AlphabetPattern2 {
    public static void main(String[] args) {
        int n = 4;
        for (int i = 0; i < n; i++) {
            char ch;

            if (i % 2 == 0) {
                ch = (char)('a' + i);   // first row lowercase
            } else {
                ch = (char) ('A' + i ); // B, C, D
            }

            for (int j = 0; j < n; j++) {
                System.out.print(ch + " ");
            }

            System.out.println();
        }
    }
}

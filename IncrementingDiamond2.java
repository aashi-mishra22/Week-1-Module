import java.util.Scanner;

public class IncrementingDiamond2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = 5;

        // Upper Part
        for(int i = 1; i <= n; i++) {

            for(int j = 1; j <= n - i; j++)
                System.out.print(" ");

            for(int j = 1; j <= i; j++)
                System.out.print((i + 2) + " ");

            System.out.println();
        }

        // Lower Part
        for(int i = n - 1; i >= 1; i--) {

            for(int j = 1; j <= n - i; j++)
                System.out.print(" ");

            for(int j = 1; j <= i; j++)
                System.out.print((i + 2) + " ");

            System.out.println();
        }

        sc.close();
    }
}

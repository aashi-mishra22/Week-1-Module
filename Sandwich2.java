import java.util.Scanner;

public class Sandwich2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int start = 3;

        for(int i = 5; i >= 1; i--) {

            for(int j = 1; j <= i; j++) {
                System.out.print(start + " ");
            }

            start++;
            System.out.println();
        }

        sc.close();
    }
}

import java.util.Scanner;

public class Pattern11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern(n);
    }

    static void pattern(int n){
        for (int i = 0; i < n ; i++) {
            for (int j = 1; j <= i ; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k <= n - i - 1; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}

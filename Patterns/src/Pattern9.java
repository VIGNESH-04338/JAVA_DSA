import java.util.Scanner;

public class Pattern9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern(n);
    }

    static void pattern(int n){
        for (int i = 0; i <= n; i++) {
            for (int j = 1; j <= i ; j++) {
                System.out.print("  ");
            }
            for (int k = n - i; k >= 0 ; k--) {
                System.out.print("* ");
            }
            for (int l = 1; l <= n - i ; l++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

import java.util.Scanner;

public class Pattern8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern(n);
    }

    static void pattern(int n){
        for (int i = 1; i <= n ; i++) {
            for (int j = n - i; j > 0 ; j--) {
                System.out.print("  ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            for (int l = 2; l <= i ; l++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

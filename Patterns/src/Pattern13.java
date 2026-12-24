import java.util.Scanner;

public class Pattern13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        pattern(n);
    }

    static void pattern(int n){
        for(int i = 1; i < n; i++){
            for (int j = 1; j <= n-i ; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                if(j == 1 || j == i){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
        for (int l = 1; l <=(n*2)-1 ; l++) {
            System.out.print("*");
        }
    }
}

import java.util.ArrayList;
import java.util.Arrays;

public class SearchingInMatrix {
    public static void main(String[] args) {
        int[][] arr = {
                {18, 9, 12,},
                {36, -4, 91},
                {44, 33, 16}
        };

        int target = 91;

        int[] ans = {-1, -1};


        for(int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr.length; j++) {
                if (arr[i][j] == target){
                    ans[0] = i;
                    ans[1] = j;
                }
            }
        }

        System.out.println(Arrays.toString(ans));
    }
}

public class MaxIn2dArray {

    static int max(int[][] arr){
        int maxi = Integer.MIN_VALUE;

        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if(arr[row][col] > maxi){
                    maxi = arr[row][col];
                }
            }
        }

        return maxi;
    }

    public static void main(String[] args) {
        int[][] arr = {
                {23, 4, 1},
                {18, 12, 3, 9},
                {78, 99, 34, 56},
                {21, 45}
        };
        System.out.println(max(arr));
    }
}

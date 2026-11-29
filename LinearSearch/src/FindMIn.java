public class FindMIn {

    static int min(int[] arr){
        int mini = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] < mini){
                mini = arr[i];
            }
        }
        return mini;
    }

    public static void main(String[] args) {
        int[] arr = {18, 12, -7, 3, 14, 28};
        System.out.println(min(arr));
    }
}

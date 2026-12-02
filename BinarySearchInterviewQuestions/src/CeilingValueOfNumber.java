public class CeilingValueOfNumber {
    public static void main(String[] args) {
        int arr[] = {2, 3, 5, 9, 14, 16, 18};
        int target = 17;
        int ans = ceilValueOfNumber(arr, target);
        System.out.println(ans);
    }

    static int ceilValueOfNumber(int[] arr, int target){
        int start = 0, end = arr.length - 1;

        boolean isAsc = arr[start] < arr[end];

        while(start <= end){
            int mid = start + (end - start) / 2;


            if(target < arr[mid]){
                end = mid - 1;
            }
            else if(target > arr[mid]){
                start = mid + 1;
            }
            else {
                return arr[mid];
            }
        }
        return arr[start];
    }
}

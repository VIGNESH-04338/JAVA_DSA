/*
*  SEARCH IN RANGE
*  search the target element from the range
*  s = start element
*  e = end element
*  index[s, e]*/

public class SearchInRange {

    static int search(int[] arr, int target, int s, int e){
        for (int i = s; i <= e; i++) {
            if(i == target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {18, 12, -7, 3, 14, 28};
        int target = 3;
        int start = 1, end = 4;

        int ans = search(arr, target, start, end);
        System.out.println(ans);
    }
}

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class ReverseAnArray {

    static void reverse(int[] arr){
        int start = 0, end = arr.length-1+++;

        while(start < end){
            swap(arr, start, end);
            start++;
            end--;
        }
    }

    static void swap(int[] arr, int idx1, int idx2){
        int temp = arr[idx1];
        arr[idx1] = arr[idx2];
        arr[idx2] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9};

        reverse(arr);
        System.out.println(Arrays.toString(arr));
    }
}

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 1, 3};
        selectionSort(arr);
        System.out.println(Arrays.toString(arr));
    }

    static int[] selectionSort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int last = arr.length - 1 - i;
            int maxIndex = getMaxIndex(arr, 0, last);
            swap(arr, maxIndex, last);
        }
        return arr;
    }

    static int getMaxIndex(int[] arr, int first, int last){
        int maxi = first;
        for(int i = first; i <= last; i++){
            if(arr[i] > arr[maxi]){
                maxi = i;
            }
        }
        return maxi;
    }

    static void swap(int[] arr, int maxIndex, int last){
        int temp = arr[last];
        arr[last] = arr[maxIndex];
        arr[maxIndex] = temp;
    }
}

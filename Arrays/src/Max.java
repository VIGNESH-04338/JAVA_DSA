public class Max {

    static int max(int[] arr){
        int maxi = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > maxi){
                maxi = arr[i];
            }
        }
        return maxi;
    }
    public static void main(String[] args) {
        int[] arr= {1, 3, 15, 7, 11};
        System.out.println(max(arr));
    }
}

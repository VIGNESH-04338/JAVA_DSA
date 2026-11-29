public class NumberExistsOrNor {

    static int numExists(int[] arr, int target){

        if(arr.length == 0){
            return -1;
        }

        for(int index = 0; index < arr.length; index++){
            int element = arr[index];
            if(element == target){
                return index;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int target = 77;
        int[] arr = {18, 12, 9, 14 ,77, 50};
//        int[] arr = {};
        System.out.println(numExists(arr, target));
    }
}

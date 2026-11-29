public class EvenDigits {

    public static void main(String[] args) {
        int[] nums = {18, 124, 9, 1764, 98, 1};
        System.out.println(findNumbers(nums));

//        System.out.println(digits(8649));

        // This is another method to find the number of digits
//         System.out.println(digits2(-23456));
    }

    // Main function to count the even digit numbers
    static int findNumbers(int[] nums){
        int count = 0;
        for(int num : nums){
            if(even(num)){
                count++;
            }
        }
        return count;
    }

    // Function to check the number wheather it is even or not
    static boolean even(int num){
        int numberOfDigits = digits(num);

        return numberOfDigits % 2 == 0;
    }

    // Function to count the number of digits in NUM
    static int digits(int num){

        // CASE - 1:
        // In while loop the negative numbers get rejected. So, we are converting the -ve number into positive using if condition
        if(num < 0){
            num =  num * -1;
        }

        // CASE - 2:
        // value 0(zero) is also rejected in the while loop
        if(num == 0){
            return 1;
        }

        int count = 0;
        while(num > 0){
            count++;
            num /= 10;
        }

        return count;
    }

    // Another method to find the digits
    static int digits2(int num){

        if(num < 0){
            num = num * -1;
        }
        return (int)(Math.log10(num)) + 1;
    }
}

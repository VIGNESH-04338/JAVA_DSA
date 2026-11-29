public class MaxWealth{
    public static void main(String[] args) {

        // Input 1:
//        int[][] accounts = {
//                {1, 2, 3},
//                {3, 2, 1}
//        };

        // Input 2:
//        int[][] accounts = {
//                {1, 5},
//                {7, 3},
//                {3, 5}
//        };

        // Input 3:
//        int[][] accounts = {
//                {2, 8, 7},
//                {7, 1, 3},
//                {1, 9, 5}
//        };
        System.out.println(maximumEWealth(accounts));
    }

    static int maximumEWealth(int[][] accounts){
        int ans = Integer.MIN_VALUE;
        for(int person = 0; person < accounts.length; person++){
            int sum = 0;
            for (int account = 0; account < accounts[person].length; account++) {
                sum += accounts[person][account];
            }
            if(sum > ans){
                ans = sum;
            }
        }
        return ans;
    }
}

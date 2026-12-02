// Leet code : Find the smallest letter which is greater than the target


public class LeetCode744 {
    public static void main(String[] args) {
        int[] letters = {'c', 'f', 'j'};
        int target = 'a';

    }

    public char nextGreatestLetter(char[] letters, char target) {
        int start = 0, end = letters.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(target < letters[mid]){
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }

        }
        return letters[start % letters.length - 1];
    }
}

import java.util.Arrays;

public class SearchInString {

    // By using for loop
    static boolean search(String str, char target){
        if(str.isEmpty()){
            return false;
        }

        for(char ch : str.toCharArray()){
            if(ch == target){
                return true;
            }
        }
        return false;
    }

    // By using For Each loop
    static boolean search2(String str, char target){
        if(str.isEmpty()){
            return false;
        }

        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == target){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String str = "Vignesh";
        char target = 'e';
        System.out.println(search(str, target));
        System.out.println(search2(str, target));

//        System.out.println(Arrays.toString(str.toCharArray()));
    }
}

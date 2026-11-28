import java.util.ArrayList;
import java.util.*;

public class ArrayListExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        //ArrayList
        ArrayList<Integer> list = new ArrayList<>(10);

//        list.add(67);
//        list.add(12);
//        list.add(122);
//        list.add(1233);
//        list.add(167);
//        list.add(48);
//
//        list.set(0, 143);
//        list.remove(4);
//
//        System.out.println(list);

        for(int i = 0; i < 5; i++){
            list.add(sc.nextInt());
        }

        for(int i = 0; i < 5; i++){
            System.out.print(list.get(i) + " ");
        }
    }
}
package nitish.com;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // syntax
        ArrayList<Integer> list = new ArrayList<Integer>(10);
        // add the items
//        list.add(67);
//        list.add(456);
//        list.add(234);
//// update the containn
//        System.out.println(list);
//        list.set(0,99);
//        System.out.println(list);
//        //remove
//        list.remove(2);
//        System.out.println(list);
//        //System.out.println(list.contains(43894));

        //input
        for (int i=0; i<5;i++){
            list.add(in.nextInt());
        }
        for (int i=0; i<5;i++){
            System.out.println(list.get(i));// pas  index here, list [index] syntex not working here
        }
//        System.out.println(list);
    }
}

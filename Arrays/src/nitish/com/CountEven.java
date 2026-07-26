package nitish.com;

import java.util.ArrayList;

public class CountEven {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        int even = countEven(list);
        System.out.println(even);

    }
    static int countEven(ArrayList<Integer>list){
        int count=0;
        for(int i =0;i<list.size();i++){
            if(list.get(i) %2==0){
                count++;

            }
        }
        return count;
    }
}

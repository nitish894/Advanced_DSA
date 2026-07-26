package nitish.com;

import java.util.ArrayList;

public class RemoveNegaNum {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(-2);
        list.add(5);
        list.add(-1);
        list.add(8);
        list.add(3);
        list.add(-7);
        removeNegative(list);
        System.out.println(list);
    }
    static void removeNegative(ArrayList<Integer>list){
        for(int i=0;i<list.size();i++){
            if(list.get(i)<0){
                list.remove(i);
                i--;
            }
        }
    }
}

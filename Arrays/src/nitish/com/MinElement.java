package nitish.com;

import java.util.ArrayList;

public class MinElement {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(12);
        list.add(45);
        list.add(7);
        list.add(89);
        list.add(23);

        int ans = findMin(list);
        System.out.println(ans);
    }
    static int findMin(ArrayList<Integer>list){
        int minVal=list.get(0);
        for(int i=0;i<list.size();i++){
            if(minVal>list.get(i)){
                minVal= list.get(i);

            }
        }
        return minVal;
    }
}

package nitish.com;

import java.util.ArrayList;

public class maxElement {
    public static void main(String[] args) {
        ArrayList<Integer> list =new ArrayList<>();
        list.add(12);
        list.add(45);
        list.add(7);
        list.add(89);
        list.add(23);

        int max = findMax(list);
        System.out.println("maximum element: " + max);
    }
    static int findMax(ArrayList<Integer> list){
        int maxVal=list.get(0);
        for(int i=0;i<list.size();i++){
            if(list.get(i)>maxVal){
                maxVal=list.get(i);
            }


        }
        return maxVal;
    }
}

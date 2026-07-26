package nitish.com;

import java.util.ArrayList;

public class FindDublicate {
    public static void main(String[] args) {
        ArrayList<Integer> list =new ArrayList<>();
        list.add(1);
        list.add(1);
        list.add(2);
        list.add(2);
        list.add(3);

        boolean ans = containDublicate(list);
        System.out.println(ans);



    }
    static boolean containDublicate(ArrayList<Integer>list){
        for(int i=0;i<list.size();i++){
            for(int j=0;j<list.size();j++){
                if(list.get(i).equals(list.get(j))){
                    return true;
                }


            }
        }
        return false;

    }
}

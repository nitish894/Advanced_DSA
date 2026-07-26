package nitish.com;

import java.util.ArrayList;

public class Fibo {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        int ans= sum(list);
        System.out.println(ans);

    }
    static int sum(ArrayList<Integer> list){
        int count=0;
      for(int i=0;i< list.size();i++){
          count=count+list.get(i);
      }
      return count;

    }
}

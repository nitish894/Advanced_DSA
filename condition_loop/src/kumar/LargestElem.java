package kumar;

import java.util.ArrayList;

public class LargestElem {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(12);
        list.add(45);
        list.add(7);
        list.add(89);
        list.add(23);

        int ans = findMax(list);
        System.out.println(ans);
    }

    static int findMax(ArrayList<Integer> list) {
        int maxVal = list.get(0);

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) > maxVal) {
                maxVal = list.get(i);
            }
        }

        return maxVal;
    }
}
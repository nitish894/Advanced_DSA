package nitish.com;

import java.util.Arrays;
import static nitish.com.Swap.swap;

public class ReverseArr {
    public static void main(String[] args) {
        int[] arr = {1, 2, 34, 56, 67};// this is the two pointer method....

        reverse(arr);

        System.out.println(Arrays.toString(arr));
    }

    static void reverse(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }
}
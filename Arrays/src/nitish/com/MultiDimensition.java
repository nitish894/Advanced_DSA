package nitish.com;

import java.util.Arrays;
import java.util.Scanner;

public class MultiDimensition {
    public static void main(String[] args) {
       // the 2D array matix look like..
        //how can we define int [][]....

//        int[][] arr = new int[3][3]
        Scanner in = new Scanner(System.in);
//        int [][] arr = new int[3][];
//        int [][] arr2D = {
//                {1, 2, 3,},//0th index
//                {4, 5},//1st index
//                {6, 7, 8, 9,}//2nd index -> arr2D[2] ={6,7,8,9}
//        };
        int[][] arr = new int[3][2];
        System.out.println(arr.length); // give me no of rows
        //input
        for (int row=0; row<arr.length; row++){
          //for each col in every row
            for(int col =0; col<arr[row].length; col++){
                arr[row][col] = in.nextInt();
            }
        }

        //for output
//        for (int row=0; row<arr.length; row++){
//            System.out.println(Arrays.toString(arr[row]));
//        }
        for(int[] a: arr){
            System.out.println(Arrays.toString((a)));
        }



    }
}

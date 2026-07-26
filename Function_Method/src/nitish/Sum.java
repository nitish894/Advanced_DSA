package nitish;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
//     int ans = sum2();//this is the calling function via function name also known as method
//        System.out.println(ans);

        int ans = sum3(20,30);
        System.out.println(ans);
    }

    // pass the value of number when you arre calling the method in main()
    static int sum3(int a, int b){
        int sum = a+b;
        return sum;
    }

    // return the value
    static int sum2(){// here this is the method
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number 1:");
        int num1 =in.nextInt();
        System.out.println("Enter number 2:");
        int num2 =in.nextInt();
        int sum= num1 + num2;
        return sum;  // this is the return function that can use call the function...

    }
    static void sum(){ //this is the function name...
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number 1:");
        int num1 =in.nextInt();
        System.out.println("Enter number 2:");
        int num2 =in.nextInt();
        int sum= num1 + num2;
        System.out.println("the sum is =" +sum);
    }
    /*
     return_type name(argument){
    //body
    return statement; // the return type nad return statement has to be same...
    }
     */
}

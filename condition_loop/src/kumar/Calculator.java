package kumar;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        // take a input from the user does press X or x
        int ans =0;
        while(true){
            // take operator as an input
            System.out.print("Enter the operator:");
            char op = in.next().trim().charAt(0);
            if( op == '+' || op == '-' || op == '*' || op == '/' || op == '%'){
                // input two number
                System.out.print("Enter your numbers");
                int num1 = in.nextInt();
                int num2 = in.nextInt();


                //perform the operation...
                if( op == '+'){
                    ans =num1+num2;
                }
                if( op == '-'){
                    ans =num1-num2;
                }
                if( op == '*'){
                    ans =num1*num2;
                }
                if(op == '/'){
                    if(num2 !=0 ){
                        ans = num1/num2;
                    }
                }
                if(op == '%'){
                    if(num2 !=0){
                        ans= num1%num2;
                    }
                }
            }else if (op == 'x' || op == 'X'){
                break;
            }else {
                System.out.print("Invalid operation!");
            }System.out.println(ans);
        }

    }
}

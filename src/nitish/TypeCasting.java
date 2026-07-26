package nitish;

import java.util.Scanner;

public class TypeCasting {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        float num = input.nextFloat();
        System.out.println(num);

        //automatic typecasting in expressions
        //int  a = 257;
        //byte b = (byte) (a); give us 257%256=1


        int number='A';
        System.out.println(number);

    }
}

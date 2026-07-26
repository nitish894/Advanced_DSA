package nitish;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("enter the keys:");
        String fruits = in.next();

//        switch (fruits) {
//            case "Mango" -> System.out.println("king of the fruits");
//            case "Apple" -> System.out.println("A sweet red fruits");
//            case "Orange" -> System.out.println("Round fruits");
//            case "grapes" -> System.out.println("Small fruits");
//            default -> System.out.println("please enter a valid fruits");
//        }

        int day = in.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("wednesday");
                break;
            case 4:
                System.out.println("Thrusday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
        }
    }
}

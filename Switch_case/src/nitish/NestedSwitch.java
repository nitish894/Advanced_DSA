package nitish;

import java.util.Scanner;

public class NestedSwitch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int empID = in.nextInt();
        String department = in.next();
// better way to write
//        switch (empID) {
//            case 1 -> System.out.println("nitish kumar mahato");
//            case 2 -> System.out.println("rahul");
//            case 3 -> {
//                System.out.println("Employee no 3");
//
//                switch (department) {
//                    case "It" -> System.out.println("It department");
//                    case "software" -> System.out.println("Software department");
//                    default -> System.out.println("no department here in this company");
//                }
//            }
//            default -> System.out.println("Enter correct key:");
//

        switch(empID){
            case 1:
                System.out.println("nitish kumar mahato");
                break;
            case 2:
                System.out.println("rahul");
                break;
            case 3:
                System.out.println("Employee no 3");

                switch (department){
                    case "It":
                        System.out.println("It department");
                        break;
                    case "software":
                        System.out.println("Software department");
                        break;
                    default:
                        System.out.println("no department here in this company");
                }
                break;
            default:
                System.out.println("Enter correct key:");


        }
    }
}

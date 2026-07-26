package nitish;

public class StringExample {
    public static void main(String[] args) {
        String personallised=myGreet("nitish mahato");
        System.out.println(personallised);
//        String message =greet();
//        System.out.println(message);
    }

     static String myGreet(String name) {
        String message="hello " + name;
        return message;
    }

    static String greet(){
       String greeting="how are you";
       return greeting;
    }
}

package nitish;

//import java.sql.Array;
import java.util.Arrays;

public class VarArgs {
    public static void main(String[] args) {
       // fun(2,3,4,5,6,7,8,9,0,9);
        multiple(2,4,"nitish","kumar","mahato");
    }
    static void multiple(int a, int b, String...v){
        System.out.println(a);
        System.out.println(b);
        System.out.println(Arrays.toString(v));

    }
    static void fun(int ...v ){
        System.out.println(Arrays.toString(v));
    }
}

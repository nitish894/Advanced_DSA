package nitish;

public class Scope {
    public static void main(String[] args) {
         int a =10;
         int b = 20;
         String name ="nitish";

        {
            //int a =78; already initialised outside the block in the same data....
            a=100;//reassign the original ref variable to some other value....
            System.out.println(a);
            int c = 99;
            name = "rahul";
            System.out.println(name);
            System.out.println(c);
            //vlaue initialised in this block, will remain in block


            //scoping in for loops
            for(int i=0;i<4;i++){
                System.out.println(i);
            }
        }
        int c=100000;
        System.out.println(a);
       System.out.println(c);//cannot use outside the block
    }
    static void random(int marks){
        int num = 67;
        System.out.println(num);
        System.out.println(marks);
    }
}

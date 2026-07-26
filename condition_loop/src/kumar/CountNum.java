package kumar;

public class CountNum {
    public static void main(String[] args) {
        int n = 23445678;
        int count=0;
        while(n>0){
            int rem = n % 10;
            if(rem == 4) //rem is vary for search the num if we search a 5 then rem is 5 its a vary rime to time...
            {
                count++;
            }
            n = n / 10; //n/10  this is formula for the search count he number...
        }
        System.out.println(count);
    }
}

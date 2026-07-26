package nitish.com;

public class Max {
    public static void main(String[] args) {
        int[] arr ={ 1,3,23,9,18};
        System.out.println(max(arr));
    }
    static  int max(int[] arr){
        // imagine that the array is not empety
        int maxVal =arr[0];
        for(int i=1; i < arr.length; i++){
            if(arr[i] > maxVal){
                maxVal = arr[i];
            }

        }
        return maxVal;
    }
}

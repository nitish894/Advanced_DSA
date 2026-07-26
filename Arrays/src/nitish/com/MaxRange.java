package nitish.com;

public class MaxRange {
    public static void main(String[] args) {
        int[] arr = {1,2,36,78};
        System.out.println(maxRange(arr, 1,  3));

    }
    // work on edge cases here, like an array being null
    static int maxRange(int[] arr, int start, int end){

//        if(end>start){
//            return -1;
//        }
//        if(arr==null){
//            return -1;
//        }
        int maxVal = arr[start];
        for(int i=start;i<=end;i++){
            if(arr[i]> maxVal){
                maxVal= arr[i];
            }
        }
        return maxVal;
    }

}

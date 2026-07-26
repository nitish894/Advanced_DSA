package nitish.com;

public class Main {
    public static void main(String[] args) {
        int[] nums= {23,45,1,2,8,19,-3,26,16,-11};
        int target =19;
        int ans =LinearSearch(nums, target);
        System.out.println(ans);


    }
    //search te target nad return the true or false
//    static boolean LinearSearch(int[] arr, int target) {
//        if (arr.length == 0) {
//            return false;
//        }
//        //using inhanced for loop... run s for loop
//        for (int element : arr) {
//            if (element == target) {
//                return true;
//            }
//        }
//        return false;
//    }





    static int  LinearSearch(int[] arr, int target){
        if(arr.length ==0){
            return -1;
        }
        //search the target and return the element...
        //run a for loop
        for(int index=0;index<arr.length;index++){
            //check for element at evey index if it is=terget
            int element = arr[index];
            if(element == target){
                return element;
            }
        }
        // this line will exxecute if none of the number id found....
        return -1;


//    // search the array return the inndex if item found
//    //otherwise ifitem not found return -1;
//    static int  LinearSearch(int[] arr, int target){
//        if(arr.length ==0){
//            return -1;
//        }
//        //run a for loop
//        for(int index=0;index<arr.length;index++){
//            //check for element at evey index if it is=terget
//            int element = arr[index];
//            if(element == target){
//                return index;
//            }
//        }
//        // this line will exxecute if none of the number id found....
//        return -1;
    }
}

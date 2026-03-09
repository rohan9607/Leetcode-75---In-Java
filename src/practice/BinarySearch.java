package practice;

public class BinarySearch {
    static int search(int[] arr, int target){
        if (arr.length == 0) return -1;
        int midpoint = (((arr.length - 1) / 2) % arr.length);
        int start = 0;
        int end = arr.length - 1;

        while (start <= end){
            if (arr[midpoint] == target){
                return midpoint;
            }
            if (arr[midpoint] < target){
                start = midpoint + 1;
            }
            else{
                end  = midpoint - 1;
            }
            midpoint = (start + end / 2) % arr.length;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};
        System.out.println(search(arr, 1));
    }
}

package dsa.array;

public class FindTheIndexOfTargetEle {
    public static void main(String[] ar){
        int num[] = {1, 3, 5, 7, 9, 11};
        int target = 6;
        System.out.println("Index of target element is "+binarySearch(target,num));
    }
    public static int binarySearch(int target, int []arr){
        if(arr.length==0){
            return -1;
        }
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid] > target){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return -1;
    }
}

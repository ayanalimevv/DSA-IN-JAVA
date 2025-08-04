package Searching_in_Array;

public class Binary_Search {
    public static int binarySearch(int[] arr,int target){
        int low = 0, high = arr.length - 1;

        while(low<=high){
            int mid = low + (high - low) / 2;
            if(arr[mid]==target) return mid;
            else if(arr[mid]>target) high = mid -1 ;
            else low = mid + 1;
        }

        return -1;
    }
    public static void main(String[] args){


//        Array needed to be sorted
        int[] arr = {1,2,3,4,5,6};

//        Binary Search Function Call
        System.out.println(binarySearch(arr,12));

        for(int x:arr){
            System.out.println(x);
        }
    }
}

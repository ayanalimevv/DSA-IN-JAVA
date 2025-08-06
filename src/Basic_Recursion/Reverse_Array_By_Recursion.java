package Basic_Recursion;

import java.util.ArrayList;

public class Reverse_Array_By_Recursion {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        reverseArray(arr,0,arr.length - 1);

        for(int x:arr) System.out.println(x);
    }

    public static void reverseArray(int[] arr,int start,int end){
        if(start>=end) return;
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        reverseArray(arr,start+1,end-1);
    }
}

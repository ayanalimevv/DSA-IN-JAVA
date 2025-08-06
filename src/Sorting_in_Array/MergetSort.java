package Sorting_in_Array;

import java.util.ArrayList;

public class MergetSort {
    public static void main(String[] args) {
        int arr[] = {5,2,3,1,4};

    }
    public static void merge(int[] arr,int low,int mid,int high){
        int left = low;
        int right = mid+1;
        ArrayList<Integer>res = new ArrayList<>();
        while(left<=mid && right<=high){
            if(arr[left]<arr[right]){
                res.add(arr[left]);
                left++;
            }else{
                res.add(arr[right]);
                right++;
            }
        }

        while(left<=mid){
            res.add(arr[left]);
            left++;
        }

        while(right<=high){
            res.add(arr[right]);
            right++;
        }

        for(int i = low;i<=high;i++){
            arr[i]=res.get(i-low);
        }
    }

    public static void mergeSort(int[] arr,int low,int high){
        if(low==high) return;
        int mid = (low + high) / 2;
        mergeSort(arr,low,mid);
        mergeSort(arr,mid+1,high);
        merge(arr,low,mid,high);
    }
}

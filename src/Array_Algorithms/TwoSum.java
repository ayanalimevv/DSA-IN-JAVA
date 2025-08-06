package Array_Algorithms;

import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {
            0, -1, 2, -3, 1
        };
        int target = 5;

        System.out.println(twoSum(arr,target));
    }

    public static boolean twoSum(int[] arr,int target){
        HashMap<Integer,Integer>elementfreq = new HashMap<>();

        for(int i = 0;i<arr.length;i++){
            elementfreq.put(arr[i],i);
        }

        for(int i = 0;i<arr.length;i++){
            int x = arr[i];
            int complement = target - x;
            if(elementfreq.containsKey(complement) && elementfreq.get(complement)!= i){
                return true;
            }
        }
        return false;
    }
}

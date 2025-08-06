import java.util.Scanner;

public class Sliding_Window {
    public static int staticWindowSliding(int[] arr,int k){
        if(k<=0 || k> arr.length) return -1;

//        longest k length subarray sum
        int low=0, high=k-1;

        int sum = 0;
        int maxSum = 0;

        for(int i = low;i<=high;i++){
            sum+=arr[i];
        }
        maxSum = sum;

        while(high<arr.length-1){
            sum-=arr[low];
            low++;
            high++;
            sum+=arr[high];
            maxSum = Math.max(maxSum,sum);
        }

        return maxSum;
    }

    public static int variableWindowSize(int[] arr,int targetSum){
            int left=0, sum=0;
            int minLen = Integer.MIN_VALUE;

            for(int right=0;right<arr.length;right++){
                sum += arr[right];

                while(sum>=targetSum){
                    minLen = Math.max(minLen,right-left+1);
                    sum -= arr[left];
                    left++;
                }
            }

        return minLen == Integer.MIN_VALUE ? 0 : minLen;
    }

    public static void main(String[] args) {
        int[] arr = {3,4,2,1,0};
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter static size of window for which sum has to be maximum: ");
//        int k = sc.nextInt();

        System.out.println("Minimum length subarray whose sum needs to be less than k, K=");
        int lessThanSum = sc.nextInt();
        System.out.println(variableWindowSize(arr,8));
        sc.close();
    }
}

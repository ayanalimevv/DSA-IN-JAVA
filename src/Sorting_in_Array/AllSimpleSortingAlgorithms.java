package Sorting_in_Array;

public class AllSimpleSortingAlgorithms {
    public static void main(String[] args) {
            int[] arr = {5,4,3,2,1};
            insertionSort(arr);
            printArray(arr);
    }

    public static void printArray(int[] arr){
        for(int x:arr){
            System.out.println(x+" ");
        }
    }

    public static void selectionSort(int[] arr){
        for (int i = 0; i < arr.length - 1; i++) {
            int mini = i;
            for(int j= i+1; j < arr.length;j++){
                if(arr[j]<arr[i]) mini = j;
            }

            int temp = arr[i];
            arr[i] = arr[mini];
            arr[mini] = temp;
        }
    }

    public static void bubbleSort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            for(int j=0;j<arr.length - i - 1;j++){
                if(arr[j+1]<arr[j]){
                    int temp = arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }

    public static void insertionSort(int[] arr){
        for(int i = 0; i < arr.length - 1; i++){
            int j = i + 1;
            while(j>0 && arr[j]<arr[j-1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1]=temp;

                j--;
            }

        }
    }
}

package Basic_Recursion;

public class Recursion {
    public static void main(String[] args) {
        String name = "Ayan";
        printName(name,5);

        printNto1(5);
        System.out.println(sumOfN(5));
        System.out.println(factorailN(5));
        print1toN(1,5);

        backTrackNto1(5);
    }
    public static void printName(String Name, int n){
        if(n==0){
            return;
        }
        System.out.println(Name);
        printName(Name,n-1);
    }

    public static void print1toN(int i,int n){
        if(i>n) return;
        System.out.println(i);
        print1toN(++i,n);
    }

    public static void printNto1(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        printNto1(n-1);
    }

    public static void backTrackNto1(int n){
        if(n==0){
            return;
        }
        backTrackNto1(n-1);
        System.out.println(n);
    }

    public static int sumOfN(int n){
        if(n==1) return 1;
        return n + sumOfN(n-1);
    }

    public static int factorailN(int n){
        if(n==1) return 1;
        return n * factorailN(n-1);
    }

    public static int[] reverseArray(int[] arr){
        int[] temp = {1};
        return arr;
    }
}

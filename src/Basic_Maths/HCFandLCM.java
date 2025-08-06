package Basic_Maths;

import java.util.Scanner;

public class HCFandLCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println(simpleHcf(n,m));
        System.out.println(simpleHcf(n,m));
    }

//    HCF by simple iterative method
//    checking every possible from smaller number to 1
    public static int simpleHcf(int n,int m){
        int smaller = Math.min(n,m);
        for(int i = smaller; i>0; i--){
            if(n%i == 0 && m % i == 0){
                return i;
            }
        }
        return -1;
    }

//    Euclidean HCF
    public static int euclideanHCF(int n,int m){
        while(m!=0){
            int temp = m;
            m = n%m;
            n = m;
        }
        return n;
    }


}

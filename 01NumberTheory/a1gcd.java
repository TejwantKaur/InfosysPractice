import java.util.*;
import java.io.*;

class Main {
    public static int gcd(int a, int b){
        while(a>0 && b>0){
            if(a>b) a = a%b;
            else b = b%a;
        }
        
        if(a==0) return b;
        return a;
        
    }
    public static void main(String[] args) throws IOException {
        // Write your solution here
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++) arr[i] = sc.nextInt();
        
        int ans = arr[0];
        for(int i=1; i<n; i++){
            ans = gcd(ans, arr[i]);
        }
        
        System.out.println(ans);
    }
}

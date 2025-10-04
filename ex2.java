package DSA;

// Fibonacci Series

import java.util.Scanner;
public class ex2 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter an Integer:  ");
        int n=s.nextInt();

        int a = 0;
        int b = 1;
        int c;
        // System.out.print(a+" "+b+" ");
        for(int i = 2; i<n; i++){
            
            c = a+b;
            
            a = b;
            b = c;
        }
        System.out.print(b+" ");

        s.close();
    }
}

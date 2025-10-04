package DSA;

import java.util.Scanner;

//Reverse the number

public class ex4 {
    public static void main(String[] args){
        Scanner s= new Scanner(System.in);
        System.out.print("Enter the Number: ");
        int val = s.nextInt();
        int rev = 0;
        while(val>0){
            int temp = val%10;
            rev = (rev *10)+ temp;
            val = val/10;
        }
        System.out.println("Reversed Number: "+rev);
        s.close();
    }
}

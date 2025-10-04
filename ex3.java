package DSA;

//Counting the number of Occurences
import java.util.Scanner;
public class ex3 {
    public static void main(String[] args){
        Scanner s= new Scanner(System.in);
        System.out.print("Enter the Input: ");
        int val = s.nextInt();
        System.out.print("Enter the number: ");
        int num = s.nextInt();
        int count=0,n;
        while (val>0){
            n = val % 10;
            if(n == num){
                count++;
            }
            val = val/10;
        }
        System.out.println("Total Occurance of "+num+" is "+count);
        s.close();
    }
}

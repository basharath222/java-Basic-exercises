package DSA;
import java.util.Scanner;

//Checking whether a number is Prime or Not



public class ex6 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a postive Integer: ");
        int n = s.nextInt();
        boolean check = checkPrime(n);
        if(check){
            System.out.println(n+" is a Prime Number");
        }
        else{
            System.out.println(n+" is not a Prime Number");
        }
        s.close();
    }
    static boolean checkPrime(int n){
        
        int  i = 2;
        while(i<=n/2){
            if(n%i == 0){
                return false;
            }
            i++;
        }
        return true;
    }
}

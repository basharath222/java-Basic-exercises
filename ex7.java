package DSA;

import java.util.Scanner;

//Checking whether a number is an Amstrong or Not

public class ex7 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a postive Integer: ");
        int n = s.nextInt();
        boolean check = checkArmStrong(n);
        if (check){
            System.out.println(n+" is an Armstrong number");
        }
        else{
            System.out.println(n+" is not an Armstrong number");
        }

        s.close();
    }

    static boolean checkArmStrong(int n){
        double count = 0;
        double res = 0;
        int copy = n;
        while(copy>0){
            
            copy = copy/10;
            count++;
        }
        copy = n;
        while(copy>0){
            double temp = copy%10;
            res = res+Math.pow(temp,count);
            copy = copy/10;           
        }        
        if ((int)res == n){
            return true;
        }
        return false;
    }
}

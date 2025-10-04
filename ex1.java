package DSA;

// Starting character checking program

import java.util.Scanner;
public class ex1{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a charatacter or String: ");
        char ch = s.next().trim().charAt(0);
        if(ch>='a' && ch<='z'){
            System.out.println("Starts with LowerCase!");
        }
        else{
            System.out.println("Starts with UpperCase!");
        }
        s.close();
    }
}
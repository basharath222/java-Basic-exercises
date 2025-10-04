package DSA;

//Infinite Calculator

import java.util.Scanner;
public class ex5 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Welcome to Infinite Calculator!\n Press 'Q' or 'q' to Quit");
        while(true){
            System.out.println("Enter the Operator: ");
            char op = s.next().trim().charAt(0);
            if(op == '+' || op == '-' || op == '*' || op == '/' || op == '%'  ){
                System.out.println("Enter 2 Integers: ");
                int n1 = s.nextInt();
                int n2 = s.nextInt();
                int ans=0;
                if(op == '+'){
                    ans = n1 +n2;
                }
                if(op == '-'){
                    ans = n1 -n2;
                }
                if(op == '*'){
                    ans = n1 *n2;
                }
                if(op == '/'){
                    ans = n1 /n2;
                }
                if(op == '%'){
                    ans = n1 %n2;
                }
                System.out.println("Answer is: "+ans);
            }
            else if(op == 'Q' || op == 'q'){
                System.out.println("Thanks For Calculating!!!");
                break;
            }
            else{
                System.out.println("Invalid Operator!!!");
            }

            
        }
        s.close();
    }
}

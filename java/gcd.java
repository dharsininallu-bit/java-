import java.util.Scanner;
public class gcd {
    public static void main(String[]args){
        int a,b;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the  first number:");
         a= in.nextInt();
         System.out.println("Enter the second number:");
         b= in.nextInt();
         while(b!=0)
         {
            int temp=b;
            b=a%b;
            a=temp;

         }
         System.out.println("GCD of two numberis"+a);
        }
    }
import java.util.Scanner;
public class lcm{
    public static void main(String[]args){
        int a,b,x,y;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the  first number:");
         a= in.nextInt();
         System.out.println("Enter the second number:");
         b= in.nextInt();
         System.out.println("Enter the second number:");
         b= in.nextInt();
         x=a;
         y=b;
         while(b!=0)
         {
            int temp=b;
            b=a%b;
            a=temp;
         }
         int lcm=(x*y)/a;
         System.out.println("LCM  of two numberis"+lcm);
        }
    }
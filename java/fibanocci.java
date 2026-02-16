import java.util.Scanner;
public class fibanocci{
    public static void main(String[]args){
        int n;
        int a,b,c;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the  first number:");
         n= in.nextInt();
        a=0;
        b=1;
         System.out.print(a+" "+b+" ");
        for(int i=1;i<=n;i++)
        {
            
           c=a+b;
           a=b;
           b=c;
           System.out.print(c+" ");
        }
    }
}
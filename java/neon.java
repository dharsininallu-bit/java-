import java.util.Scanner;
public class neon{
    public static void main(String[]args){
        int n,temp;
        int sum=0;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the  number:");
         n= in.nextInt();
        int num=n*n;
        temp=num;
        while(temp!=0){
            int number=temp%10;
            sum=sum+number;
            temp=temp/10;
         }
         System.out.println(sum);
         if(num==sum)
         {
            System.out.println("Neon number");
         }
         else{
            System.out.println(" not Neon number");
         }
        }
    }

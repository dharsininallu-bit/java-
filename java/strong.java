import java.util.Scanner;
public class strong{
    public static void main(String[]args){
        int n,num;
        int sum=0;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the  number:");
         n= in.nextInt();
        num=n;
        while(num!=0)
        {
           int rem =num%10;
            int fact=1;
           for(int i=1;i<=rem;i++)
           {
        
            fact=fact*i;

           }

            sum=sum+fact;
           num=num/10;

        }
        System.out.println(sum);
          if (sum == n && n != 0) {
            System.out.println("Strong number");
        } else {
            System.out.println("Not a strong number");
        }
    }
}

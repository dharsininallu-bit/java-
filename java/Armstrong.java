import java.util.Scanner;
public class Armstrong {
    public static void main(String[]args){
        int n,d,h;
         int sum=0;
         int count=0;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the number:");
         n= in.nextInt();
         d=h=n;
         while(n!=0)
         {
           n=n/10;
           count++;
         }
         while(d!=0)
         {
            int rem=d%10;
            int power=(int)Math.pow(rem,count);
            sum=sum+power;
            d=d/10;
         }
         
        
         if(h==sum)
         {
             System.out.println("the number is armstrong");
         }
         else{
            System.out.println("the number is not armstrong");
         }
    }

}

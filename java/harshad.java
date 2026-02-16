import java.util.Scanner;
public class harshad{
    public static void main(String[]args){
        int num,n;
         int sum=0;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the number:");
         num= in.nextInt();
         n=num;
         while(n!=0){
            int number=n%10;
            sum=sum+number;
            n=n/10;
         }
         System.out.println(sum);
       if (sum != 0 && num % sum == 0)
            System.out.println("Harshad number");
        else
            System.out.println(" not Harshad number");
    }
}

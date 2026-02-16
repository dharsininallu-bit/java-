import java.util.Scanner;
public class perfect{
    public static void main(String[]args){
        int n;
        int sum=0;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the  first number:");
         n= in.nextInt();
        for(int i=1;i<n/2;i++)
        {
            if(n%i==0)
            {
                sum=sum+i;
            }
        }
        if (sum == n && n != 0) {
            System.out.println("Perfect number");
        } else {
            System.out.println("Not a perfect number");
        }
    }
}

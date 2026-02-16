import java.util.Scanner;
public class natural {
    public static void main(String[]args){
        int num;
         int sum;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the number:");
         num= in.nextInt();
         sum=num*(num+1)/2;
         System.out.println(" the sum of "+num+"natural numbers"+sum);
    }
}


import java.util.Scanner;
public class sum {
    public static void main(String[]args){
        int num;
         int sum=0;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the number:");
         num= in.nextInt();
         while(num!=0){
            int number=num%10;
            sum=sum+number;
            num=num/10;
         }
        System.out.println(sum);
    }
}


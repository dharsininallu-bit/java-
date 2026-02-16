import java.util.Scanner;
 public class Palin{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num;
        int reverse=0;
        System.out.println("Enter the number ");
        num = in.nextInt();
        while(num!=0)
        {
             int r=num%10;
             reverse = reverse* 10+r;
             num=num/10;
        }
        if(reverse==num)
        System.out.println("the given number is palindrome");
       else
        System.out.println("the given number is  not palindrome");
    
    }
}
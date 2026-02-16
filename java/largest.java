import java.util.Scanner;
public class largest {
    public static void main(String[]args){
        int num,temp;
        int maxdigit=0;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the number:");
         num= in.nextInt();
         temp=num;
         while(temp!=0)
         {
            int digit=temp%10;
            if(digit>maxdigit)
            {
                maxdigit=digit;
            }
            temp=temp/10;

         }
System.out.println("largest number in "+num+"is"+maxdigit);
        }
    }


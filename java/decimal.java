import java.util.Scanner;
public class decimal {
    public static void main(String[]args){
        int num,temp;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the number:");
         num= in.nextInt();
         temp=num;
         String binary="";
         if(temp==0){
                binary="0";
         }
         else{
            while(temp>0)
            {
                int rem=temp%2;
                binary=rem+binary;
                temp=temp/2;

            }
         }
         System.out.println("Binary number of"+num+"is"+binary);
        }
    }
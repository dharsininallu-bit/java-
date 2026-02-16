import java.util.Scanner;
public class digits {
    public static void main(String[]args){
        int num;
         int count=0;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the number:");
         num= in.nextInt();
         while(num!=0){
            num=num/10;
            count++;
         }
         System.out.println(count);
        }
    }
    

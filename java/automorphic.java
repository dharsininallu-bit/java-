 import java.util.Scanner;
public class automorphic{
    public static void main(String[]args){
        int num;
         Scanner in =new Scanner(System.in);
         System.out.println("Enter the  number:");
         num= in.nextInt();
        int square=num*num;
    
if(square%10== num%10){
    System.out.println("Automorphic number ");
       }
else{
    System.out.println(" Not Automorphic number ");
}
    
    }
}


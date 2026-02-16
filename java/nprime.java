
import java.util.Scanner;
class nprime{
    public static  void main(String[] args){

int num;

Scanner in = new Scanner (System.in); 
System.out.println("Enter the number"); 
 num = in.nextInt();

for (int n = 2; n <= num; n++) {
            boolean isPrime = true;

            for (int i = 2; i <= n / 2; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            };

   if (isPrime) { 
                System.out.print(n + " ");
}
}
}
}

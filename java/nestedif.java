/*import java.util.Scanner;*/
public class nestedif {
    public static void main (String[]args){
        /*int n;
        int r=1;
        Scanner in =new Scanner(System.in);
        System.out.println("enter the number ");
        n=in.nextInt();
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=i;j++){
                System.out.print(r +" ");
                r++;
            }
            System.out.println();
        }
        
           int n=4;
           int sum=0;
           int digits=0;
           for(int i=1;i<=n;i++)
        {
                digits=digits*10+9;
                sum=sum+digits;
                 System.out.println(sum);
   
}
                 
                int n=4;
                for(int i=n;i>=1;i--)
        {
            for(int j=i;j<n;j++){
                System.out.print(" ");
            }
                for(int k=1;k<=(2*i)-1;k++)
                {
                    System.out.print("*");
                }
               System.out.println();
}
       */        
               int n=3;
                for(int i=n;i>=1;i--)
        {
            
                for(int k=1;k<=(2*i)-1;k++)
                {
                    System.out.print("*");
                }
               System.out.println();
}
/* 
int n=4;
       for(int i=1;i<=n;i++)
        {
            for(int j=i;j<=n;j++){
                System.out.print(" ");
            }
                for(int k=1;k<=(2*i)-1;k++)
                {
                    System.out.print("*");
                }
               System.out.println();
            }
                for(int i=n-1;i>=1;i--)
        {
            for(int j=i;j<=n;j++){
                System.out.print(" ");
            }
                for(int k=1;k<=(2*i)-1;k++)
                {
                    System.out.print("*");
                }
               System.out.println();
    }
               


    int n=4;
       for(int i=1;i<=n;i++)
        {
            for(int j=i;j<n;j++){
                System.out.print(" ");
            }
                for(int k=1;k<=i;k++)
                {
                    System.out.print(k);
                }
                for(int k=i-1;k>=1;k--)
                {
                    System.out.print(k);
                }
                System.out.println();
            }
                
            

        int rows = 5;
        int cols = 5;

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {

                // print # for border positions
                if (i == 1 || i == rows || j == 1 || j == cols) {
                    System.out.print("#");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
            */
    }
}

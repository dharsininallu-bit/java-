
 /* SEARCH THE ELEMENT IN AN ARRAY
 
 public class array {
    public static void main(String[]args){
    int[] a={1,2,3,4,5,6,7,8,9,10};
    int key =6;
    for(int i=0;i<a.length;i++){
        if(a[i]==key)
            System.out.println("found at"+i);
    
}
        */

/* DULICATE ELEMENT

        int arr[] = {1, 2, 1, 2, 3, 1};

        System.out.println("Duplicate elements:");

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == -1) 
                continue;

            boolean isDuplicate = false;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    isDuplicate = true;
                    arr[j] = -1; 
                }
            }

            if (isDuplicate) {
                System.out.println(arr[i]);
            } 
        }
    }
} */
 /* CREATING AN ARRAY 
 import java.util.Scanner;
 public class array{
    public static void main(String[] args)
    {
        int[] a=new int[5];
        Scanner in =new Scanner(System.in);
        int i;
        int sum=0;
        System.out.println("Enter the numbers:");
        for( i=0;i<=a.length-1;i++)
        {
            a[i]=in.nextInt();
            sum=sum+a[i];
        }
         System.out.println(sum);
         for( i=0;i<=a.length-1;i++){
        System.out.println(a[i]);
        }   
    }
 }*/
/* PRINT TABLES 
public class array{
    public static void main(String[] args)
    {
        int table=2;
        System.out.println(" second table");
        for(int i=1;i<=10;i++)
        {
            int pro=i*table;
            System.out.println(i+"*"+table+"="+pro);
        }
    }
}
    */  
   /* PRINT MIDDLE ELEMENT */ 
   import java.util.Scanner;
 public class array{
    public static void main(String[] args)
    {
        Scanner in=new Scanner(System.in);
        int n;
        System.out.println("Enter the length of array:");
        n=in.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=in.nextInt();
        }
         for(int i=0;i<n;i++)
         {
            System.out.print(a[i]+" ");
         }
         if (n % 2 == 1) {
            System.out.println("Middle element: " + a[n / 2]);
        } else {
            System.out.println("Middle elements: " + a[(n / 2) - 1] + " " + a[n / 2]);
        }
        }
    }

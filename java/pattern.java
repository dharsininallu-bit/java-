/*hallow square star pattern
public class pattern {
    public static void main(String[] args)
    {
        int n=5;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=5;j++)
                if(i==1||i==n||j==1||j==n)
                {
                    System.out.print("*");
                }
                else 
                {
                    System.out.print(" ");
                }
                System.out.println("");
        }
    }
}
 */

/* RHOMBUS
public class pattern {
    public static void main(String[] args)
    {
        int n=5;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n-i;j++)
                {
                    System.out.print(" ");
                }
                for(int k=1;k<=n;k++)
                {
                    System.out.print("*");
                }
                System.out.println("");
            }
        }
    }



           public class pattern {
    public static void main(String[] args)
    {
        int n=5;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=i-1;j++)
                {
                    System.out.print(" ");
                }
                for(int k=1;k<=n;k++)
                {
                    System.out.print("*");
                }
                System.out.println("");
            }
        }
    }
        */
       public class pattern {
    public static void main(String[] args)
    {
        int n=5;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n;j++)
                if(i==1||i==n||j==1||j==n||i==j||i+j==n+1)
                {
                    System.out.print("*");
                }
                else 
                {
                    System.out.print(" ");
                }
                System.out.println("");
        }
    }
}
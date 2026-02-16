   /*public class numbersys{
    public static void main(String[]args){
   int value;
   String bin="1001101";
     String octal="";
while(bin.length()%3!=0)
{
bin="0"+bin;
}
for(int i=0;i<bin.length();i=i+3)
{
    value=0;
    value+=(bin.charAt(i)-'0')*4;
     value+=(bin.charAt(i+1)-'0')*2;
      value+=(bin.charAt(i+2)-'0')*1;
    
       octal=octal+value;
   }
   System.out.println(octal);
   }
}*/


/* ADDITION OF TWO INTEGER 
public class numbersys{
public static void main(String []args)
{
  long  num1=5876543210111111111L;
  long num2= 1234567897333333333L;
long sum=0;
int carry=0;
long place =1;
while(num1!=0||num2!=0)
{
    int digit1=(int)(num1%10);
    int digit2=(int)(num2%10);
    int temp=digit1+digit2+carry;
    int digits=temp%10;
     carry=temp/10;
    sum=sum+(digits*place);
    place=place*10;
    num1=num1/10;
    num2=num2/10;
}
if(carry>0)
    {
        sum=sum+carry*place;
    }

System.out.println(sum);
}
}


public class numbersys{
public static void main(String []args)
{
    int dec=44;
    int dec1=43;
    String hex="";
 String hexa="";
    while(dec>0)
    {
        int rem=dec%16;
        if(rem<10)
        {
            hex=rem+hex;
        }
        else{
            rem=(char)(rem-10+'A');
            hex=rem+hex;
        }
    }
    System.out.println(hex);
    while(dec1>0)
    {
        int rem1=dec1%16;
        if(rem1<10)
        {
           hexa=rem1+hexa;
        }
        else{
            rem1=(char)(rem1-10+'A');
            hexa=rem1+hexa;
        }
    }
    System.out.println(hexa);
}
}

*/

public class numbersys{
public static void main(String []args)
{
    


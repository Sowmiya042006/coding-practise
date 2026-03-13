
import java.util.Scanner;

public class currency
{
    static void currencycount(int n)
    {
       int a=n/2000;
       n%=2000;
       int b=n/500;
       n%=500;
       int c=n/200;
       n%=200;
       int d=n/100;
       n%=100;
       System.out.println("2000 notes: "+a);
       System.out.println("500 notes: "+b);
       System.out.println("200 notes: "+c);
       System.out.println("100 notes: "+d);

    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        currencycount(n);
    }
    
}
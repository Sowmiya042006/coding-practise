
import java.util.Scanner;

public class strongnum 
{
    static int fact(int temp)
    {
        int factvalue=1;
        for(int i=temp;i>=1;i--)
        {
            factvalue=factvalue*i;
        }
        return factvalue;
    }
    static boolean strong(int n)
    {
        int t=n;
        int sum=0;
        while(t>0)
        {
            int temp=t%10;
            sum=sum+fact(temp);
            t=t/10;
        }
        if(sum==n)
        {
            return true;
        }
        return false;
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(strong(n))
        {
           System.out.print("Strong Number");
        }
        else{
            System.out.println("Not a STrong Number");
        }
    }
}


import java.util.*;
public class sumofproductsum 
{
    static boolean sop(int t)
    {
        int sum=0;
        int num=t;
        int product=1;
        while(t>0)
        {
            int temp=t%10;
            sum=sum+temp;
            product=product*temp;
            t=t/10;
        }
        if((sum+product)==num)
        {
            return true;
        }
        return false;
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int start=sc.nextInt();
        int end=sc.nextInt();
        for(int i=start;i<=end;i++)
        {
            int a=i;
            int t=i;
            if(sop(t))
            {
                System.out.println(a);
            }
    
        }
    }
}

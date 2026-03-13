
import java.util.Scanner;

public class buscount
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int bus=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
        }
        int sum=0;
        int c=1;
        for(int i=0;i<n;i++)
        {
            if(sum+a[i]<=bus)
            {
                sum=sum+a[i];
            }
            else
            {
               sum=a[i];
               c++;
            }
            
            
        }
        System.out.println(c);
    }
    
}

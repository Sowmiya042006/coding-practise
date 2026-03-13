
import java.util.Scanner;

public class secondmax
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        int max=Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            a[i]=sc.nextInt();
            max=Math.max(max,a[i]);
        }
        int smax=Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            if(a[i]>smax && a[i]<max)
            {
                smax=a[i];
            }
        }
        System.out.println(smax);
    }
}

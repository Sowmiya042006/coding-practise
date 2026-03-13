
import java.util.Scanner;

public class equilibrium
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++) 
        {
            a[i]=sc.nextInt();
        }
        int index=-1;
        for(int i=0;i<n;i++)
        {
            int left=0;
            int right=0;
            for(int j=0;j<i;j++)
            {
                left=left+a[i];
            }
            for(int j=i+1;j<n;j++)
            {
                right=right+a[i];
            }
            if(left==right)
            {
               System.out.print(i);
               return;
            }
        }
        System.out.print(index);
    }
    
}

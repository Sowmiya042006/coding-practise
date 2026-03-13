
import java.util.*;

public class pairing 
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
        Arrays.sort(a);
        int left=0;
        int right=n-1;
        while(left<=right)
        {
             if(left==right)
             {
                System.out.println(a[right]+": "+0);
             }
            else
            {
                System.out.println(a[right]+": "+a[left]);
            }

            right--;
            left++;
        }
        
    }
}

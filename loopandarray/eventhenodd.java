
import java.util.Scanner;

public class eventhenodd 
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
        int left=0;
        int right=n-1;
        while(left<right)
        {
            if(a[left]%2!=0 && a[right]%2==0)
            {
                int t=a[left];
                a[left]=a[right];
                a[right]=t;
                left++;
                right--;
            }
            else if(a[left]%2==0)
            {
                left++;
            }
            else if(a[right]%2!=0)
            {
                right--;
            }
            
        }
        for(int i=0;i<n;i++) 
        {
            System.out.print(a[i]+" ");
        }
    }
    
}

import java.util.*;
public class pascaltriangle
{
    public static void pascal(int n)
    {
        for(int i=0;i<n;i++) 
        {
            int current=1;
            for(int j=0;j<=i;j++)
            {
                System.out.print(current+" ");
                current=current*(i-j)/(j+1);
            }
            System.out.println();
        }
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        pascal(n);
    }
}
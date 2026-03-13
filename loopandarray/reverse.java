
import java.util.Scanner;

public class reverse 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int ans=0;
        ans=ans*10+(n%10);
        ans=ans*10+(n%100);
        ans=ans*10+(n%1000);
        System.out.println(ans);
    }
    
}

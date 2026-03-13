
import java.util.Scanner;

public class sum 
{
    public static void main(String[] args) {
        {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int sum=0;
            while(n>9)
            {
                sum=0;
             while(n>0)
             {
                int temp=n%10;
                sum=sum+temp;
                n=n/10;
             }
            n=sum;
            }
            System.out.print(n);
        }
    }
}

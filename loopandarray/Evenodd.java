
import java.util.Scanner;
public class Evenodd 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String r=((n&1)==1)?"Odd":"Even";
        System.out.print(r);
    }
    
}

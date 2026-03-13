
import java.util.Scanner;

public class positive 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String r=n>0?"positive":(n==0)?"zero":"negative";
        System.out.println(r);
        
    }
    
}

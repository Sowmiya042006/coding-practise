import java.util.*;
public class Addfldigit 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int v=Math.abs(n);
        /*int first=v/1000;
        int last=v%10;*/
        int s=(v/1000)+(v%10);
        System.out.println(s);


    }
    
}

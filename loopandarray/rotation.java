import java.util.Scanner;

public class rotation 
{
    static boolean isrotate(String s1,String s2)
    {
       String n=s1+s2;
       if(n.contains(s2))
       {
         return true;
       }
       return false;
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        if(isrotate(s1,s2))
        {
            System.out.print("s2 is the rotation of s1");
        }
        else
        {
            System.out.print("s2 is not the rotation of s1");
        }

    }
    
}

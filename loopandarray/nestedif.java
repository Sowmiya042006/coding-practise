import java.util.*;
public class nestedif
{
    public static boolean numlen(long aadhar)
    {
        int c=0;
        while(aadhar>0)
        {
            aadhar=aadhar/10;
            c++;
        }
        if(c==8)
        {
            return true;
        }
        return false;
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        long aadhar=sc.nextLong();
        if(age>18)
        {
            if(numlen(aadhar))
            {
                System.out.println("Eligible to vote");
            }
            else
            {
                 System.out.println("Aadhar not valid");
            }
        }
        else
        {
            System.out.println("Not eligible to vote");
        }
    }
}
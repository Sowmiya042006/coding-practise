import java.util.*;
class InvalidAgeException extends Exception
{
    String msg;
    InvalidAgeException(String msg)
    {
        super(msg);
    }
}
public class customexception
{
    public static void checkage(int age)
    {
        try
        {
            if(age<18)
            {
                throw new InvalidAgeException("Age must be greater than 18");
            }
             else
            {
                System.out.println("Eligible to vote");
            }
        }
        catch(InvalidAgeException e)
        {
            System.out.println(e);
        }
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        checkage(age);
    }
}
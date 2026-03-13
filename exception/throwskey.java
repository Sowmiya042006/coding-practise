import java.util.*;
class InvalidAgeException extends Exception
{
    String msg;
    InvalidAgeException(String msg)
    {
        super(msg);
    }
}
public class throwskey
{
    public static void checkage(int age) throws InvalidAgeException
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
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        
         try
        { 
            checkage(age);
        }
        catch(InvalidAgeException e)
        {
            System.out.println(e);
        }
    }
}
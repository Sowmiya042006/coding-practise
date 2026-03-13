
import java.util.*;
class InvalidLoginException extends Exception
{
    String msg;
    InvalidLoginException(String msg)
    {
        super(msg);
    }
}
public class LoginAuthentication 
{
    public static void checkname(String Username,String Password)throws InvalidLoginException
    {
        //if(Username.equals("null") || Password.equals("null"))//
        if(Username.isEmpty() || Password.isEmpty())
        {
           throw new NullPointerException("Input cannot be empty");
        }
        if(!Username.equals("admin") || !Password.equals("pass123"))
        {
            throw new InvalidLoginException("Invalid Credentials");
        }
       System.out.println("Login Successful");
        
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        String Username=sc.nextLine();
        String Password=sc.nextLine();
        try
        {
           checkname(Username,Password);
        }
        catch(NullPointerException e)
        {
            System.out.println(e);
        }
        catch(InvalidLoginException e)
        {
            System.out.print(e);
        }
    }
    
}

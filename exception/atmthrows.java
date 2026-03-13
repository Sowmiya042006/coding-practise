
import java.util.*;
class InsufficientFundsException extends Exception
{
    String msg;
    InsufficientFundsException(String msg)
    {
        super(msg);
    }
}

public class atmthrows
{
    public static void atmwithdraw(int balance,int withdraw) throws InsufficientFundsException
    {
            if(withdraw<0)
            {
                throw new IllegalArgumentException("Amount should not be negative");
            }
            if(balance<withdraw)
            {
                throw new InsufficientFundsException("Not enough balance");
            }
        
                System.out.println("Withdraw successful");
                System.out.println("Remaining: "+(balance-withdraw));
            
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int balance=sc.nextInt();
        int withdraw=sc.nextInt();
      
         try
        {  
            atmwithdraw(balance,withdraw);
        }
        catch(IllegalArgumentException e)
        {
            System.out.print(e);
        }
        catch(InsufficientFundsException e)
        {
            System.out.print(e);
        }
    }
    
}


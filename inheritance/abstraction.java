package inheritance;
import java.util.*;
abstract class Payment
{
    int amount;
    Payment(int amount)
    {
        this.amount=amount;
    }
    abstract void pay();
    void showamount()
    {
        System.out.print("Amount: "+amount);
    }
}
class Creditcard extends Payment
{
    Creditcard(int amount)
    {
        super(amount);
    }
    void pay()
    {
        System.out.println("paid"+amount+" using creditcard");
    }
}
class Debitcard extends Payment
{
    Debitcard(int amount)
    {
        super(amount);
    }
    void pay()
    {
        System.out.println("paid "+amount+" using Debitcard");
    }
}
public class abstraction 
{
    public static void main(String[] args) 
    {
        Payment p1=new Creditcard(500);
        Payment p2=new Debitcard(800);
        p1.pay();
        p1.showamount();
        p2.pay();
        p2.showamount();
    }
}

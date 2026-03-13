package multithread;
import java.util.*;
class Odd extends Thread
{
    public void run()
    {
        for(int i=1;i<=20;i=i+2)
        {
            System.out.println(i);
        }
    }
}
class Even extends Thread
{
    public void run()
    {
        for(int i=2;i<=20;i=i+2)
    {
       
            System.out.println(i);
        
    }
    } 
}
public class Evenandodd 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        Odd o=new Odd();
        Even e=new Even();
        o.start();
        e.start();

    }
}

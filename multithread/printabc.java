package multithread;

import java.util.Scanner;

class ThreadA extends Thread
{
    public void run()
    {
        for(int i=0;i<3;i++)
        {
            System.out.println("A");
            try
            {
                Thread.sleep(2000);
            }
            catch(InterruptedException e)
            {
                System.out.println("e");
            }
        }
    }
}
class ThreadB extends Thread
{
    public void run()
    {
        for(int i=0;i<3;i++)
        {
            System.out.println("B");
            System.out.println("A");
            try
            {
                Thread.sleep(3000);
            }
            catch(InterruptedException e)
            {
                System.out.println("e");
            }
        }
    }
}
class ThreadC extends Thread
{
    public void run()
    {
        for(int i=0;i<3;i++)
        {
            System.out.println("C");
            System.out.println("A");
            try
            {
                Thread.sleep(4000);
            }
            catch(InterruptedException e)
            {
                System.out.println("e");
            }
        }
    }
}

public class printabc 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        ThreadA a=new ThreadA();
        ThreadB b=new ThreadB();
        ThreadC c=new ThreadC();
       
        try
        {
             a.start();
             a.join();
             b.start();
             b.join();
             c.start();
            c.join();
        }
        catch(InterruptedException e)
        {
            System.out.print(e);
        }





    }
}

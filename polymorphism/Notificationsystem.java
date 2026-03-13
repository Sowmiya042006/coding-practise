import java.util.*;
class Notification
{
    public void send()
    {
        System.out.println("Sending Notification");
    }
}
class EmailNotification extends Notification
{
    public void send()
    {
         System.out.println("Sending EmailNotification");
    }
    
}
class SMSNotification extends Notification
{
    public void send()
    {
         System.out.println("Sending SMSNotification");
    }
    
}
class PushNotification extends Notification
{
    public void send()
    {
        System.out.println("Sending PushNotification");
    }
    
}
public class Notificationsystem
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        Notification n;
        n=new Notification();
        n.send();
        n=new EmailNotification();
        n.send();
        n=new SMSNotification();
        n.send();
        n=new PushNotification();
        n.send();
    
    }
}

package string;
import java.util.*;
public class goodorbad 
{  
    static boolean isGood(String s)
    {
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            int cv=0;
            int cc=0;
            if(ch=='a' ||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                cv++;
                cc=0;
            }
            else if(ch=='?')
            {
                cv++;
                cc++;
            }
            else
            {
                cc++;
                cv=0;
            }
            if(cv>=3 || cc>=5)
            {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        if(isGood(s))
        {
            System.out.println("Bad String");
        }
        else
        {
            System.out.print("Bad String");
        }
    }
    
}

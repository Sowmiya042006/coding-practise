package string;
import java.util.*;
public class autobio
{
    static boolean autobionum(String s)
    {
        /*for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)>s.length())
            {
                return false;
            }
        }*/
        int freq[]=new int[10];
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            freq[ch-'0']++;
        }
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)-'0'!=freq[i])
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
        if(autobionum(s))
        {
            System.out.println("Autobiographic number");
        }
        else{
            System.out.print("Not Autobiographic number");
        }
    }
}
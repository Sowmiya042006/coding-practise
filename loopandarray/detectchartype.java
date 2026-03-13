
import java.util.Scanner;

public class detectchartype 
{
    static String chartype(char ch)
    {
        if((ch>='A' && ch<='Z') || (ch>='a' && ch<='z'))
        {
            return "Alphabet";
        }
        else if(ch>='0' && ch<='9')
        {
            return "Number";
        }
        return "Special Character";
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().charAt(0);
        System.out.print(chartype(ch));
    }
    
}

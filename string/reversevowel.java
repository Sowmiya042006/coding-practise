package string;
import java.util.Scanner;

public class reversevowel
{
    static boolean isvowel(char ch)
    {
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
        {
            return true;

        }
        return false;
    }
    static String reversevow(String s)
    {
      char[] c=s.toCharArray();
      int left=0;
      int right=c.length-1;
      while(left<right)
      {
        while(left<right && !isvowel(c[left]))
        {
            left++;
        }
        while(left<right && !isvowel(c[right]))
        {
            right--;
        }
        char temp=c[left];
        c[left]=c[right];
        c[right]=temp;
        left++;
        right--;
      }
      return new String(c);
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.print(reversevow(s));
    }
}
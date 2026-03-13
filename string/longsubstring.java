package string;
import java.util.Scanner;
public class longsubstring 
{
    static int longsub(String s)
    {
       int left=0;
       int max=0;
       int[] freq=new int[256];
       for(int right=0;right<s.length();right++)
       {
          freq[s.charAt(right)]++;
          while(freq[s.charAt(right)]>1)
          {
            freq[s.charAt(left)]--;
            left++;
          }
          max=Math.max(right-left+1,max);
       }
       return max;
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.print(longsub(s));
    }
}

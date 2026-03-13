package string;

import java.util.Scanner;

public class maxvowsub 
{
    static boolean isvowel(char ch)
    {
       if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
       {
        return true;
       }
       return false;
    }
    static int longvow(String s,int k)
    {
       int max=0;
       int vow=0;
       for(int i=0;i<s.length();i++)
       {
        char ch=s.charAt(i);
          if(isvowel(ch))
          {
             vow++;
          }
          if(i>=k)
          {
            if(isvowel(s.charAt(i-k)))
            {
                vow--;
            }
          }
          max=Math.max(max,vow);
       }
       return max;
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int k=sc.nextInt();
        int ans=longvow(s,k);
        System.out.print(ans);
    }
}

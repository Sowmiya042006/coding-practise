package recursion;

import java.util.*;

public class minimumdiv 
{
    public static int findGCD(int a,int b)
    {
        if(b==0)
          return a;
        return findGCD(b,a%b);
    }
    public static int mindeletion(int[] nums,int numsD[])
    {
       Arrays.sort(nums);
       int g=numsD[0];
       for(int i=1;i<numsD.length;i++)
       {
        g=findGCD(g,numsD[i]);
       }
       for(int i=0;i<nums.length;i++)
       {
        if(nums[i]%g==0)
        {
            return i;
        }
       }
       return -1;
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++)
        {
            nums[i]=sc.nextInt();
        }
        int m=sc.nextInt();
        int numsD[]=new int[m];
        for(int i=0;i<m;i++)
        {
            numsD[i]=sc.nextInt();
        }
        System.out.println(mindeletion(nums,numsD));

    }
}

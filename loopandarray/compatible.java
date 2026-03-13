import java.util.*;
public class compatible 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int l1=sc.nextInt();
        int l2=sc.nextInt();
        if(l1!=l2)
        {
            System.out.println("Not compatible");
            return;
        }
        int a1[]=new int[l1];
        for(int i=0;i<l1;i++)
        {
            a1[i]=sc.nextInt();
        }
        int a2[]=new int[l2];
        for(int i=0;i<l2;i++)
        {
            a2[i]=sc.nextInt();
        }
        for(int i=0;i<l1;i++)
        {
            if(a1[i]<a2[i])
            {
                System.out.print("Not Comaptible");
                return;
            }
        }
        System.out.print("Compatible");


    }
}

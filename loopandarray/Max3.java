
import java.util.Scanner;

public class Max3 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        /*int fmax=(a>b)?a:b;
        int max=(c>fmax)?c:fmax;
        int max=(a>b && a>c)?a:(b>c)?b:c;*/
        int max=(a>b)?((a>c)?a:c):((b>c)?b:c);
        System.out.print(max);
    }
    
}

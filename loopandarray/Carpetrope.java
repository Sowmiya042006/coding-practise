
import java.util.Scanner;

public class Carpetrope 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        int b=sc.nextInt();
        int rope=2*(l+b);
        int carpet=l*b;
        System.out.println("Length of rope: "+rope);
        System.out.println("Area of the carpet: "+carpet);
    }
}

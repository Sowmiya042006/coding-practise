
import java.util.Scanner;

public class numberguess 
{
    public static void main(String[] args) 
    {
        Scanner sc =new Scanner(System.in);
        int secret=sc.nextInt();
        int num=0;
        do
        {
            num=sc.nextInt();
            if(num==secret)
            {
                System.out.print("Congradulations! You guessed the correct number");
            }
            else
            {
                System.out.println("Guess Again");
            }
        }
        while(num!=secret);
        {
            System.out.println("Wrong guess");
        
        }
    }
}

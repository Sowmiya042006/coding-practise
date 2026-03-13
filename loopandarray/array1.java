
import java.util.Random;

public class array1 
{
    public static void main(String[] args)
    {

        String[] s={"cat","dog"};
        Random r=new Random();
        System.out.println(s[r.nextInt(s.length)]);
    }
    
}

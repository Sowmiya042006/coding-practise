import java.util.*;
public class gradesystem 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().charAt(0);
        switch(ch)
        {
            case 'O':
            System.out.print("Excellent");
            break;
            case 'A':
            System.out.print("Very Good");
            break;
            case 'B':
            System.out.println("Good");
            break;
            case 'C':
            System.out.print("Average");
            break;
            default:
            System.out.println("Enter valid input");
        }
        
    }
}

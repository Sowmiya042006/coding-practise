
import java.util.Scanner;

public class Blackbeard 
{
  public static void main(String[] args) 
  {
      Scanner sc=new Scanner(System.in);
      int coins=sc.nextInt();
      int b=sc.nextInt();
      int l=sc.nextInt();
      int benshare=coins*b/100;
      coins-=benshare;
      int leader=coins*l/100;
      coins-=leader;
      int pirates=coins/3;
      System.out.println(benshare);
      System.out.println(leader);
      System.out.print(pirates);


  }
    
}

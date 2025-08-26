import java.util.Scanner;
public class Practice3 
{
    public static void main(String[] args) 
    {
      try (Scanner input = new Scanner(System.in)) {
        int base=input.nextInt();
        int power=input.nextInt();
        int result=1;
        for(int i=0;i<=power;i++)
        {
          result*=base;
        }  
        System.out.println(result);
      }
    }
}

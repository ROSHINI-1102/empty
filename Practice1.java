import java.util.Scanner;
public class Practice1
{
    public static void main(String[] args) 
    {
     try (Scanner input = new Scanner(System.in)) {
        int a=input.nextInt();
         for(int i=1;i<=10;i++)
         {
            System.out.println(a+"X"+i+"="+(a*i));
         }
    }

    }
}
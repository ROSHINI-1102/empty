import java.util.Scanner;
public class Practice2 
{
    public static void main(String[] args) 
    {
        try (Scanner input = new Scanner(System.in)) {
            int n=input.nextInt();
            int fact=1;
            for(int i=1;i<=n;i++)
            {
                fact*=i;
            }
            System.out.println(fact);
        }
    }
}

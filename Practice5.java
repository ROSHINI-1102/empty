import java.util.*;
public class Practice5 //swapping of two numbers
{
    public static void main(String[] args) 
    {
        try (Scanner input = new Scanner(System.in)) {
            int m=input.nextInt();
            int n=input.nextInt();
            int temp=0;
            temp=m;
            m=n;
            n=temp;
            System.out.println(m);
            System.out.println(n);
        }
    }
}

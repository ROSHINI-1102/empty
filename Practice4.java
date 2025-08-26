import java.util.Scanner;

public class Practice4 {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int odd = 0;
            int even = 0;
            
            System.out.println("Enter numbers to calculate their odd and even sums. Enter 0 to stop.");
            
            while (true) {
                int num = input.nextInt();
                
                // Exit condition
                if (num == 0) {
                    break;
                }
                
                if (num % 2 == 0) {
                    even += num;
                } else {
                    odd += num;
                }
            }
            
            System.out.println("THE ODD SUM = " + odd);
            System.out.println("THE EVEN SUM = " + even);
        }
    }
}

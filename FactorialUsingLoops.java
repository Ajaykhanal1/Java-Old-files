import java.util.Scanner;

public class FactorialUsingLoops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to find factorial: ");
        int num = sc.nextInt();
        
        // Using for loop
        int factFor = 1;
        for (int i = 1; i <= num; i++) {
            factFor *= i;
        }
        System.out.println("Factorial using for loop: " + factFor);

        // Using while loop
        int factWhile = 1;
        int j = 1;
        while (j <= num) {
            factWhile *= j;
            j++;
        }
        System.out.println("Factorial using while loop: " + factWhile);

        // Using do-while loop
        int factDoWhile = 1;
        int k = 1;
        if (num == 0) { // Special case: factorial(0) = 1
            factDoWhile = 1;
        } else {
            do {
                factDoWhile *= k;
                k++;
            } while (k <= num);
        }
        System.out.println("Factorial using do-while loop: " + factDoWhile);

        sc.close();
    }
}

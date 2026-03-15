import java.util.Scanner;

/**
 * Prime Number Tester
 * @author Vincent Cavaliere
 */
public class Prime {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);
        String playAgain;

        do {

            System.out.print("Enter a whole number to test if prime: ");
            int number = keyboard.nextInt();

            boolean isPrime = testForPrime(number);

            if(isPrime)
                System.out.println(number + " is prime");
            else
                System.out.println(number + " is not prime");

            System.out.print("Enter yes to test another number, no to quit: ");
            playAgain = keyboard.next();

        } while(playAgain.equalsIgnoreCase("yes"));

        keyboard.close();
    }

    /**
     * Tests if a number is prime
     * @param number integer to test
     * @return true if prime
     */
    public static boolean testForPrime(int number) {

        if(number <= 1)
            return false;

        int sqrt = (int)Math.sqrt(number);

        for(int i = 2; i <= sqrt; i++) {
            if(number % i == 0)
                return false;
        }

        return true;
    }
}

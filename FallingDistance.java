import java.util.Scanner;

/**
 * Program Description
 * Calculates falling distance for each second.
 * @author Vincent Cavaliere
 * @version v1.0
 */
public class FallingDistance {

    public static final double ACCELERATION = 9.8;

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Please enter how many seconds to compute: ");
        int numOfSecs = keyboard.nextInt();

        System.out.println("\nTime (secs)    Distance (m)");
        System.out.println("---------------------------");

        for(int i = 1; i <= numOfSecs; i++) {
            double distance = getDistance(i);
            System.out.printf("%-14d %.1f\n", i, distance);
        }

        keyboard.close();
    }

    /**
     * Calculates falling distance
     * @param seconds number of seconds falling
     * @return distance fallen
     */
    public static double getDistance(int seconds) {
        return 0.5 * ACCELERATION * Math.pow(seconds, 2);
    }
}

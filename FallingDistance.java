import java.util.Scanner;
/**
 * Program Description
 * 1) create a Scanner object for user input
 * 2) create variables for distance (double) and number of seconds (int)
 * 3) ask user to enter how many seconds to compute
 * 4) use a for loop to run from 1 up to the number of seconds entered
 * 5) in each loop, call getDistance() to calculate distance fallen for that second
 * 6) display time and distance in a formatted table with 2 decimal places
 * 7) close program
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version v1.0
 * @since 10/1/2025
 */
public class FallingDistance{
    //public constant for acceleration
    public static final double ACCELERATION = 9.8;

    public static void main (String[] args) {
        //create Scanner object
        Scanner keyboard = new Scanner(System.in);
        //double var for distance
        double distance;
        //int var for numOfSecs
        int numOfSecs;
        //Display Please enter how many seconds to compute:
        System.out.print("Please type how many seconds to compute: ");
        //get input from user for numOfSecs
        numOfSecs = keyboard.nextInt();
        //Display Time(secs) Distance(m) such that the output lines up nicely. Think escape chars here (ie \t
        System.out.println("Time(secs)\tDistance(m)");
        //Possibly add ========= under Time and Distance, see Lab5 output example
        System.out.println("=========");
        //for loop that runs for each second 
        for (int t = 1; t <= numOfSecs; t++) {
            // distance is assigned by getDistance() that passes current second from for loop
            distance = getDistance(t);
            // Display current second and distance with nice formatting (2 dec places for distance). printf will work well here
            System.out.printf("%d\t\t%.2f\n", t, distance);
        }
        //end main
    }

    /**
     * Put getDistance javadocs here. Include description along with @param and
    @return tags
     *  @param seconds The time in seconds
     *  @return The distance in meters
     *  public static double getDistance(int seconds) {
     */

        public static double getDistance(int seconds) {
        return 0.5 * ACCELERATION * Math.pow(seconds, 2);
    }
    //Create getDistance header with correct return type and parameter. Since static method is calling, must be static. Can be public or private
    //the body just needs to be a single statement, a return that calculates distance. See Lab5 for the formula
    //end class
}

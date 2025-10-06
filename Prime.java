import java.util.Scanner;
/**
* Program Description
* 1) create Scanner object for user input
* 2) create boolean, int, and String variables (isPrime, number, playAgain)
* 3) use a do-while loop to allow user to test multiple numbers
* 4) ask user to enter a whole number > 2 to test if it’s prime
* 5) call testForPrime() method to check if number is prime
* 6) display result to user using if-else statement
* 7) ask user if they want to test another number (yes/no)
* 8) continue loop if user enters yes (ignore case)
* 9) end program
*
* @author Nathan Ocampo, nocampo005@student.sdccd.edu
* @version v1.0
* @since 10/5/2025
*/
public class Prime {
    public static void main (String[] args) {
        //boolean var isPrime
        boolean isPrime;
        //int var number //original number to test
        int number;
        //String var playAgain //string to test to calc another number
        String playAgain;

        //create Scanner object
        Scanner keyboard = new Scanner(System.in);

        //do{ //get program working first and then incorporate do while to play again
        do {
            //Display message to user, something like Enter a whole number>2 (ie 19) to test if prime
            System.out.print("Type in a whole number > 2 (e.g., 19) to test if prime: ");
            //Create a Scanner object or JOptionPane to get user input and assign to number
            number = keyboard.nextInt();

            //set isPrime to the result of testForPrime(number)
            isPrime = testForPrime(number);

            //if else to test if isPrime. Display number and whether prime.
            if (isPrime) {
                System.out.println(number + " is a prime number.");
            } else {
                System.out.println(number + " is not a prime number.");
            }

            //Display message to test another number, something like Enter yes to test another number, no to quit
            System.out.print("Type in yes to test another number, no to quit: ");
            //set playAgain to user choice
            playAgain = keyboard.next();
        //}//while to see if playAgain is String yes (recommend method that ignores case
        } while (playAgain.equalsIgnoreCase("yes"));

        //end main
    }

    /**
    * Checks whether a number is prime.
    * @param inNumber The number to test
    * @return true if the number is prime, false otherwise
    */
    //write header here for testForPrime. Can be public or private, but needs to be static. Return type? Needs 1 param
    public static boolean testForPrime(int inNumber) {
        //int var inNumberSqRt //gets input from user and takes square root. this shortens the testing and makes more efficient
        int inNumberSqRt;
        //set inNumberSqRt to (int)Math.sqrt(param var). NOTE:We need to cast as an int.
        inNumberSqRt = (int)Math.sqrt(inNumber);
        //boolean var isPrimeMeth set to true, assumes number is prime
        boolean isPrimeMeth = true;

        //for(int i=2;isPrimeMeth&&i<=inNumberSqRt;i++){ //declare and set int var to 2 //Can start here vs 1 for one less run
        for (int i = 2; isPrimeMeth && i <= inNumberSqRt; i++) {
            //create an if to see if inNumber is divisible by i
            if (inNumber % i == 0) {
                //if true set isPrimeMeth=?
                isPrimeMeth = false;
            }
        }
        //return ?
        return isPrimeMeth;
        //end testForPrime
    }
    //end Prime
}
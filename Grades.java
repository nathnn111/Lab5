import java.util.Scanner;
import java.io.*; //Note - Since we are using multiple classes from java.io, we can use the * wildcard vs listing each individually. Any 2+, it is best to use *
/**
 * Program Description
 * 1) Create String variables for input and output file names
 * 2) Get input file name using getInFile()
 * 3) Get output file name using getOutFile()
 * 4) Call processFile() to handle reading, processing, and writing grade data
 * 5) Display completion message to console
 *
 * @author Nathan Ocampo, nocampo005@student.sdccd.edu
 * @version v1.0
 * @since 10/4/2025
 */
public class Grades {

    public static void main(String[] args) throws IOException {
        String inFile = getInFile();
        String outFile = getOutFile();
        processFile(inFile, outFile);
        System.out.println("Grade processing completed");
        System.out.println("You can retrieve the output file at, " + outFile);
    }

    /**
     * Uses Scanner to prompt the user for an input file name/path.
     * Keeps prompting until a file is found.
     * @return the input file path/name
     * @throws IOException
     */
    public static String getInFile() throws IOException {
        Scanner keyboard = new Scanner(System.in);
        String inFileName;
        File inFile;
        while (true) {
            System.out.print("Type in the name of the input file (ie input.txt): ");
            inFileName = keyboard.nextLine();
            inFile = new File(inFileName);
            if (inFile.exists()) {
                break;
            } else {
                System.out.println("Input file cannot be found. Please try again.");
            }
        }
        return inFileName;
    }

    /**
     * Uses Scanner to prompt the user for an output file name/path.
     * @return the output file path/name
     */
    public static String getOutFile() {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Type in the name of the output file (ie output.txt): ");
        return keyboard.nextLine();
    }

    /**
     * Reads the input file line by line. Each line contains integer grades
     * terminated by -1 (sentinel). For each line produce the counts for
     * As/Bs/Cs/Ds/Fs, the high, the low, and the average (1 decimal).
     *
     * @param inFileName  input file path/name
     * @param outFileName output file path/name (will be overwritten)
     * @throws IOException
     */
    public static void processFile(String inFileName, String outFileName) throws IOException {
        File inputFile = new File(inFileName);
        Scanner fileScanner = new Scanner(inputFile);
        PrintWriter out = new PrintWriter(outFileName); // creates new file or overwrites

        int set = 1;
        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine();
            Scanner lineScanner = new Scanner(line);

            // counters & accumulators
            int As = 0, Bs = 0, Cs = 0, Ds = 0, Fs = 0;
            int total = 0, count = 0;
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;

            // read ints on the line until sentinel -1
            while (lineScanner.hasNextInt()) {
                int number = lineScanner.nextInt();
                if (number == -1) {
                    break;
                }
                // update counts
                if (number >= 90) As++;
                else if (number >= 80) Bs++;
                else if (number >= 70) Cs++;
                else if (number >= 60) Ds++;
                else Fs++;

                // update min/max/total/count
                if (number < min) min = number;
                if (number > max) max = number;
                total += number;
                count++;
            }

            // write results for this set
            out.println("Set " + set + " of grades calculated");
            if (count == 0) {
                out.println("No grades to average");
            } else {
                double avg = (double) total / count;
                out.println("Number of As: " + As);
                out.println("Number of Bs: " + Bs);
                out.println("Number of Cs: " + Cs);
                out.println("Number of Ds: " + Ds);
                out.println("Number of Fs: " + Fs);
                out.println("The high score was: " + max);
                out.println("The low score was: " + min);
                out.printf("The avg score is: %.1f%n", avg);
            }

            set++;
            lineScanner.close();
        }

        fileScanner.close();
        out.close();
    }
}
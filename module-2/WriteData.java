/* Author: Wade Eckert
 * Course: CSD 420 - Advanced Java Programming
 * Professor: Professor Darrell Payne
 * Assignment: Module 2.2 - Binary Data File I/O
 * Date: December 7, 2026
 *
 * Description: Generates arrays of five random integers and five random doubles,
 * then appends their values to a binary data file. Creates the file if needed.
 */

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class WriteData {

    // Constants for the array size and file path.
    private static final int ARRAY_SIZE = 5;
    private static final String FILE_PATH = "C:\\CSD\\CSD-420\\module-2\\WadeEckertdatafile.dat";

    public static void main(String[] args) {

        // Create arrays to hold five random integers and five random doubles.
        int[] integers = new int[ARRAY_SIZE];
        double[] doubles = new double[ARRAY_SIZE];
        Random random = new Random(); // Create a Random object to generate random numbers.

        // Fill both arrays: integers from 1 through 100 and doubles from 0.0 up to, but excluding, 100.0.
        for (int i = 0; i < ARRAY_SIZE; i++) {
            integers[i] = random.nextInt(100) + 1; // nextInt(100) generates 0-99, so add 1 to get 1-100.
            doubles[i] = random.nextDouble() * 100.0; // nextDouble() generates 0.0-0.999..., so multiply by 100.0 to get 0.0-99.9...
        }

        // The true argument enables appending; a missing file is created automatically.
        // Buffering collects output in memory, and the data stream writes complete numeric values.
        try (DataOutputStream output = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(FILE_PATH, true)))) {

            // Store all five integers first so the reader knows which data type comes next.
            for (int value : integers) {
                output.writeInt(value);
            }

            // Store all five doubles immediately after the integers to complete one data set.
            for (double value : doubles) {
                output.writeDouble(value);
            }
        
        // The try-with-resources statement automatically closes the stream and flushes its buffered output.
        // If an exception occurs, the catch block handles it and prints an error message.
        } catch (IOException exception) {
            System.out.println("Could not write the data: " + exception.getMessage());
            return;
        }

        // Reaching this point means the stream closed successfully and flushed its buffered output.
        System.out.println("Data saved to: " + FILE_PATH);
        System.out.println("Integers: " + Arrays.toString(integers));
        System.out.println("Doubles: " + Arrays.toString(doubles));
    }
}
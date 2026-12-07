/* Author: Wade Eckert
 * Course: CSD 420 - Advanced Java Programming
 * Professor: Professor Darrell Payne
 * Assignment: Module 2.2 - Binary Data File I/O
 * Date: December 7, 2026
 *
 * Description: Reads and displays every set of five integers and five doubles
 * previously saved in the binary data file by WriteData.
 */

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

public class ReadData {

    // Constants for the array size and file path.
    private static final int ARRAY_SIZE = 5;
    private static final String FILE_PATH = "C:\\CSD\\CSD-420\\module-2\\WadeEckertdatafile.dat";

    // Five four-byte integers plus five eight-byte doubles occupy 60 bytes per data set.
    private static final int BYTES_PER_SET = ARRAY_SIZE * (Integer.BYTES + Double.BYTES);

    public static void main(String[] args) {

        // Create a File object to represent the binary data file.
        File file = new File(FILE_PATH);

        // Check for the existence of the data file and its size before attempting to read it.
        // If the file is missing, inform the user and exit.
        if (!file.isFile()) {
            System.out.println("Data file not found. Run WriteData first.");
            return;
        }

        // Check the file size to ensure it contains complete data sets of five integers and five doubles.
        long fileSize = file.length();

        // If the file is empty, inform the user and exit.
        if (fileSize == 0) {
            System.out.println("The data file is empty. Run WriteData to add values.");
            return;
        }

        // Reject an incomplete data set instead of silently ignoring its remaining bytes.
        // This checks if the file size is a multiple of the expected bytes per data set.
        if (fileSize % BYTES_PER_SET != 0) {
            System.out.println("The file size does not match complete data sets. The file may be incomplete.");
            return;
        }

        // A long supports counting data sets even if the file grows beyond the range of an int.
        long numberOfSets = fileSize / BYTES_PER_SET;

        // Use a try-with-resources statement to automatically close the input stream after reading.
        // Buffering collects input in memory, and the data stream reads complete numeric values.
        try (DataInputStream input = new DataInputStream(new BufferedInputStream(new FileInputStream(file)))) {

            // Read and display each complete data set of five integers and five doubles.
            // The outer loop iterates through each data set, while the inner loops read the integers and doubles.
            for (long setNumber = 1; setNumber <= numberOfSets; setNumber++) {
                int[] integers = new int[ARRAY_SIZE];
                double[] doubles = new double[ARRAY_SIZE];

                // Read the integers first, matching the writer's exact order and data type.
                for (int i = 0; i < ARRAY_SIZE; i++) {
                    integers[i] = input.readInt();
                }

                // The next five values belong to the double array for this same data set.
                for (int i = 0; i < ARRAY_SIZE; i++) {
                    doubles[i] = input.readDouble();
                }

                System.out.println("Data set " + setNumber + ":");
                System.out.println("Integers: " + Arrays.toString(integers));
                System.out.println("Doubles: " + Arrays.toString(doubles));
                System.out.println();
            }

        // If an exception occurs during reading, the catch block handles it and prints an error message.
        } catch (IOException exception) {
            System.out.println("Could not read the data: " + exception.getMessage());
        }
    }
}
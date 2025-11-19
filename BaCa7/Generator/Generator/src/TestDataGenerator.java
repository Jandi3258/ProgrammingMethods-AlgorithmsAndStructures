import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class TestDataGenerator {

    public static void main(String[] args) {
        int numberOfSets = 5; // Number of datasets
        int maxSetSize = 20; // Maximum size of each dataset
        long maxValue = 50000000; // Maximum value for the numbers
        String fileName = "test_data.txt"; // Output file

        try {
            generateTestData(numberOfSets, maxSetSize, maxValue, fileName);
            System.out.println("Test data generated successfully in " + fileName);
        } catch (IOException e) {
            System.err.println("Error generating test data: " + e.getMessage());
        }
    }

    public static void generateTestData(int numberOfSets, int maxSetSize, long maxValue, String fileName) throws IOException {
        Random random = new Random();
        FileWriter writer = new FileWriter(fileName);

        writer.write(numberOfSets + "\n");

        for (int i = 0; i < numberOfSets; i++) {
            int setSize = random.nextInt(maxSetSize) + 1;
            writer.write(setSize + "\n");

            for (int j = 0; j < setSize; j++) {
                long number = random.nextLong() % (2 * maxValue + 1) - maxValue;
                writer.write(number + " ");
            }
            writer.write("\n");
        }

        writer.close();
    }
}

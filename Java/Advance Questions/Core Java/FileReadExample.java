import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class FileReadExample {
    public static void main(String[] args) {
        try {
            // Create a FileReader to read the file
            FileReader reader = new FileReader("filehandle.txt");

            // Wrap it in a BufferedReader for efficient reading
            BufferedReader br = new BufferedReader(reader);

            String line;
            System.out.println("Reading file content:");
            
            // Read the file line by line
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            // Close both readers
            br.close();
            reader.close();

        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}

//reader.read() → reads one character at a time

//And wrap it in a BufferedReader for reading full lines

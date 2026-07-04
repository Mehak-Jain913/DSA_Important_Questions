import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileReadHasLine {
    public static void main(String[] args) {
        try {
            // Create a File object for the file you want to read
            File file = new File("filehandle.txt");

            // Create a Scanner object to read the file
            Scanner sc = new Scanner(file);

            System.out.println("Reading file content:");

            // Check if the file has another line
            while (sc.hasNextLine()) {
                // Read and print the next line
                String line = sc.nextLine();
                System.out.println(line);
            }

            // Close the scanner
            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
            e.printStackTrace();
        }
    }
}

/*The File class represents a file or directory path in your computer.

It does not read or write the content of the file.

It’s mainly used to:

Check if a file exists

Get the file’s name or size

Create or delete files/folders

Pass the file reference to other classes like Scanner, FileReader, etc.

Think of File like a "handle" or "address" of a file — it just points to the file.

*/

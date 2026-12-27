import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class LineReverser {
    public static void main(String[] args) {
        ArrayList<String> lines = new ArrayList<String>();
        int lineCount = 0;

        File inputFile = new File("input.txt");

        try {
            if (inputFile.createNewFile()) {
                
                FileWriter setupWriter = new FileWriter(inputFile);
                setupWriter.write("First Line\nSecond Line\nThird Line\n");
                setupWriter.close();
            }
        } catch (IOException e) {
            System.out.println("Could not create input.txt automatically.");
            e.printStackTrace();
        }

        
        try {
            Scanner reader = new Scanner(inputFile);

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                lines.add(line);
                lineCount++;
            }
            reader.close(); 

        } catch (FileNotFoundException e) {
            System.out.println("Error: input.txt not found.");
            e.printStackTrace();
            return; 
        }

        
        try {
            FileWriter writer = new FileWriter("reversed.txt");

            for (int i = lines.size() - 1; i >= 0; i--) {
                writer.write(lines.get(i) + "\n");
            }
            writer.close(); 

           
            System.out.println("Success: Content reversed successfully!");
            System.out.println("Total lines processed: " + lineCount);

        } catch (IOException e) {
            System.out.println("An error occurred while writing the file.");
            e.printStackTrace();
        }
    }
}
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Gradebook {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);
        File file = new File("gradebook.txt");

    
        try {
            FileWriter writer = new FileWriter(file);
            System.out.println("Enter student records");
            System.out.println("Type 'exit' to finish entering data.");

            while (true) {
                System.out.print("Enter record: ");
                String input = inputScanner.nextLine();

                if (input.equalsIgnoreCase("exit")) {
                    break;
                }
                
                writer.write(input + "\n");
            }
            writer.close(); 

        } catch (IOException e) {
            System.out.println("An error occurred while saving records.");
            e.printStackTrace();
        }

        try {
            Scanner reader = new Scanner(file);
            System.out.println("\nStudent Data");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
            reader.close(); 

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }

        System.out.print("\nEnter Roll No to search for their grade: ");
        String searchRollNo = inputScanner.nextLine();
        boolean found = false;

        try {
            Scanner searchReader = new Scanner(file);
            
            while (searchReader.hasNextLine()) {
                String record = searchReader.nextLine();
                
                if (record.contains(searchRollNo)) {
                    System.out.println("Record Found: " + record);
                    found = true;
                    break;
                }
            }
            searchReader.close(); 

            if (!found) {
                System.out.println("No student record found with following Roll No: " + searchRollNo);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }

        inputScanner.close();
    }
}

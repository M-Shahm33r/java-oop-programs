import java.io.File;
import java.util.Scanner;
import java.util.Date;

public class FileInfo {
    public static void main(String[] args) {

        Scanner inputScanner = new Scanner(System.in);
        
        
        System.out.print("Enter the filename (with extension): ");
        String fileName = inputScanner.nextLine();
        
        File f = new File(fileName);
        
        if (f.exists()) {
            
            System.out.println("\nFile Data");
            System.out.println("File Name: " + f.getName());
            System.out.println("Absolute Path: " + f.getAbsolutePath());
            
          
            long bytes = f.length();
            double kilobytes = bytes / 1024.0;
            double megabytes = kilobytes / 1024.0;
            
            System.out.println("File Size: " + bytes + " bytes");
            System.out.println("File Size: " + kilobytes + " KB");
            System.out.println("File Size: " + megabytes + " MB");
            
            
            System.out.println("Readable: " + f.canRead());
            System.out.println("Writable: " + f.canWrite());
            
           
            long modificationTime = f.lastModified();
            Date modificationDate = new Date(modificationTime);
            System.out.println("Last Modified: " + modificationDate);
            
        } else {
            System.out.println("The specified file does not exist.");
        }
        
        inputScanner.close();
    }
}

package lab4;

/**
 *
 * @author Winnux Ocampo
 */
import java.io.IOException;
import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class Record {
    // Name of the associated file
    private String filename;
    
    public Record(String n) {
        filename = n;
    }
    
    //getIntance for sole instance
    private static Record instance;
    private Record(){}
    public static Record getInstance() {
      if (instance == null) {
          instance = new Record();
      }
      return instance;
    }
    
    // Effects: Reads and prints the contents of the associated
    // file to the standard output.
    public void read() {
        try {
        // Write the code here
        File rec = new File("record.txt");
        Scanner sc = new Scanner(rec);
        while (sc.hasNextLine()) {
        filename = sc.nextLine();
        System.out.println(filename);
            }
        sc.close();
        
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
    
    // Effects: Appends the specified message, msg, to the
    // associated file.
    public void write(String msg) {
        try {
        // Write the code here
        FileWriter rec = new FileWriter("record.txt", true);
        rec.write(msg);
        rec.close();
        
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
    
    
    public static void main(String[] args) {
        // Fill the blank below that obtains the sole instance
        // of the Record class.
        // (You should not invoke the Record constructor here.)
        Record r = Record.getInstance();
        
        // Do not modify the code below
        r.write("Hello-1\n");
        r.write("Hello-2\n");
        
        System.out.println("Currently the file record.txt " +
                            "contains the following lines:");
        r.read();
    }

}

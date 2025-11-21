import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Console;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class format {
  public static void main(String[] args) throws FileNotFoundException, IOException {
    Console cons = System.console();

    String fileName = cons.readLine("Enter Your file Name: ");
    BufferedReader br = new BufferedReader(new FileReader(fileName));
    String line; 
    BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true));
    bw.newLine();
    bw.write("this is an added line");
    bw.newLine();
    bw.close();
    while ((line = br.readLine()) != null) {
      System.out.println(line);
    }
    br.close();
  }
}

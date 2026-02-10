import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintStream;

public class FileIO {
    public static void generateIO() {
        try {
            System.setIn(new FileInputStream("input.txt"));
            System.setOut(new PrintStream(new FileOutputStream("output.txt")));
        } catch (Exception e) {
            System.err.println("Error");
        }
    }
}

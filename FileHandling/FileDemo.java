package FileHandling;
import java.io.*;
public class FileDemo {
    public static void main(String[] args) throws IOException { 
        File file1 = new File("FREE FIRE.txt");
        System.out.println(file1.exists());
        
        file1.createNewFile();
        System.out.println(file1.exists());

        File dir = new File("BGMI");
        System.out.println(dir.exists());
        dir.mkdirs();
        System.out.println(dir.exists());
    }
}

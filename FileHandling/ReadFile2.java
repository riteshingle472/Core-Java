package FileHandling;
import java.io.*;

public class ReadFile2 {
    public static void main(String[] args) {
        try
        {
            File dir = new File("z");
            File file = new File(dir,"Madhya Pradesh.txt");

            FileReader fr = new FileReader(file);
            char ch[] = new char[(int)file.length()];

            fr.read(ch);

            for(char data : ch){
                System.out.print(data);
            }

            fr.close();
        }
        catch(IOException io)
        {
            System.out.println("Try Again");
            System.out.println("File Reading Error");
        }
    }   
}

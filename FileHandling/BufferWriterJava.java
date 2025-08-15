package FileHandling;

import java.io.*;

public class BufferWriterJava {
    public static void main(String[] args) throws Exception
    {
        
        File dir = new File("z");
        File file = new File(dir , "Madhya Pradesh.txt");

        FileWriter fw = new FileWriter(file , true);
        BufferedWriter bw = new BufferedWriter(fw );

        bw.newLine();
        bw.write("Mera naam hai bulla rahta hau mai khula");
        bw.newLine();;
        bw.write("Mera naam hai khote jo apane baap ke bhi nhi hote");
        
        bw.close();

        System.out.println("To see Open the File ");


    }
}

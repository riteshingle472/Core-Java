package FileHandling;

import java.io.*;
public class FileReaderJava {
    public static void main(String[] args) throws Exception {
        
        File Dir = new File("z");
        File file2 = new File(Dir,"Indore.txt");

        FileReader fr = new FileReader(file2);

        int i = fr.read();

        while(i != -1){
            System.out.print(i+"===========> ");
            System.out.println((char)i);
            i = fr.read();
        }
        
        fr.close();
    }
}

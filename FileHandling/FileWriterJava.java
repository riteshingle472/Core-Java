package FileHandling;

import java.io.*;

public class FileWriterJava {
    public static void main(String[] args) {
        

        try{
            File Mp = new File("z");
            Mp.mkdir();

            File file = new File(Mp, "Indore.txt");
            file.createNewFile();
            FileWriter fw = new FileWriter(file, true);

            fw.write("Movie Dialogue");
            fw.write("\nMafh kar na jamna mene tujhe pagli kaha ");
            fw.write("\nJamna : nhi me hu bhi thodi si ");
            fw.close();
            
        }
        catch(IOException io){
            System.out.println("File Execption "+io.getMessage());
        }
    
    }
}

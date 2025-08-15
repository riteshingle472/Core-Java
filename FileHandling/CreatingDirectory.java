package FileHandling;

import java.io.*;

public class CreatingDirectory {
    public static void main(String[] args) {
        
        File f = new File("Ritesh");

        System.out.println(f.isDirectory());
        f.mkdir();
        File file = new File(f , "ChildFile.txt");
        System.out.println(file.exists());
        try
        {   
            file.createNewFile();
        }
        catch(IOException io){
            System.out.println("File Exception");
        }

        System.out.println(f.isDirectory());
        System.out.println(file.isFile());
       
    }
    
}

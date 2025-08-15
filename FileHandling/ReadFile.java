package FileHandling;
import java.io.*;

public class ReadFile {
    public static void main(String[] args) {
        File file = null;
        try{
            File dir = new File("z");
            file = new File(dir , "Madhya Pradesh.txt");
            file.createNewFile();

            FileWriter fw = new FileWriter(file);
            fw.write("Ram Ram Ladle ");
            fw.write("Ke Kerha tha gaddi roke ga ");;
            fw.write("Asla Ham bhi rakhte hai pehlwan ");
            fw.close();
        }
        catch(IOException io ){
            System.out.println("File Writing Error ");
            System.out.println("Recheck the code ");
            System.out.println("Try again later ");
        }

        try{
            FileReader fr = new FileReader(file);

            int i= fr.read();

            while (i != -1)
            {
                System.out.print(i+"---->  ");
                System.out.println((char)i);

                i = fr.read();
            }

            fr.close();
        }
        catch(IOException io){
            System.out.println("File Error ");
            System.out.println("Re check and correct the code");
        }
        
        
    }
}

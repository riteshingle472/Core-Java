package FileHandling;

import java.io.*;
import java.util.Scanner;

public class BufferedReaderJava {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            File dir = new File("z");
            File file = new File(dir , "Madhya Pradesh.txt");

            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line = br.readLine();

            while(line != null){
                System.out.println(line);
                line = br.readLine();
            
            }

            br.close();
        }
        catch(IOException io){
            System.out.println("File Reading Error ");
            System.out.println("Recheck the code and Try Again");
            System.out.println("If you want to know what's the actual error type yes");
            
            String ans = new String(sc.nextLine());

            if(ans.equalsIgnoreCase("yes")){
                System.out.println("Error => "+io.getMessage());
            }
        }
        sc.close();
    }
}

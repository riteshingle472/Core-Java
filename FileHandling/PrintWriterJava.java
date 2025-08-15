package FileHandling;

import java.io.PrintWriter;

public class PrintWriterJava {
    public static void main(String[] args) throws Exception
     {
        PrintWriter pw = new PrintWriter("Madhya Pradesh.txt");

        pw.println("Ram Ram Ladle");
        pw.println(100);
        pw.close();
        // pw.print("Renaissance university");
        if(pw.checkError()){
            System.out.println("Error occurse while writing ");
        }else{
            System.out.println("Thankyou");
        }

        
    }
}

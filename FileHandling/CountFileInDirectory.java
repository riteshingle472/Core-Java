package FileHandling;

import java.io.*;

public class CountFileInDirectory {
    public static void main(String[] args) {
        File F = new File("Arrays");
        System.out.println(F.isDirectory());
        int count = 0;
        String str[] = F.list();

        for(String name : str){
            count ++;
            System.out.println(count+". File name is : "+name );
        }
        System.out.println();
        System.out.println("Total Numbers of File : "+count);
    }
}

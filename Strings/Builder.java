package Strings;

import java.util.Scanner;

public class Builder {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string : ");
        StringBuilder str = new StringBuilder(sc.nextLine());

        //str.append(" Ingle");

       // System.out.println(str);

        //str.setCharAt(0, 'p');
        
        str.insert(0, 'y');
        
        System.out.println(str);

        str.deleteCharAt(0);
        System.out.println(str);

        sc.close();
    }
    
}

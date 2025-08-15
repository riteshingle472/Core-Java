package FileHandling;

import java.io.*;

public class SerializationJAndDdeseriaization {

    public static void main(String[] args)throws Exception {

        //Serialization
        cricket c = new cricket("Dhoni", 5500, 42);
        FileOutputStream fos = new FileOutputStream("FREE FIRE.txt");
        BufferedOutputStream bos = new BufferedOutputStream(fos);
        ObjectOutputStream oos = new ObjectOutputStream(bos);

        oos.writeObject(c);;
        

        oos.flush();
        oos.close();

        //Deserializaton

        FileInputStream fis = new FileInputStream("FREE FIRE.txt");
        BufferedInputStream bis = new BufferedInputStream(fis);
        ObjectInputStream ois = new ObjectInputStream(bis);

        cricket cr=(cricket)ois.readObject();
        cr.show();
        ois.close();

    }
}

class cricket implements Serializable{
    private static final long serialVersionUID = 1L;

    transient String name;
    transient int runs;
    int age;

    cricket(String name, int runs , int age){
        this.name = name;
        this.age = age;
        this.runs = runs;
    }

    public void show(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(runs);
    }
    // public String toString(){
    //     return name+" "+" "+age+" "+runs;
    // }
}
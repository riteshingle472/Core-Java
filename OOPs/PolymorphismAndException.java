package OOPs;

import java.util.Scanner;

public class PolymorphismAndException {
    public static void main(String[] args) {
        cricket player = new cricket();
        test t1 = new test();
        ipl objIpl = new ipl();
        t20 t = new t20();

        player.poly(objIpl);
        System.out.println("-----------------------------------------------------");
        
        player.poly(t);
        System.out.println("-----------------------------------------------------");
       
        player.poly(t1);       
       
        /*objIpl.cricketer();
        objIpl.showData();
        System.out.println("-----------------");
        
        t.cricketer();
        t.showData();
        System.out.println("------------------------");
        
        t1.cricketer();
        t1.showData();*/
    }
}

class cricket{
    void poly(ipl ref){
        ref.cricketer();
        ref.showData();
    }
}

class ipl{
    StringBuilder name;
    int run;
    int totalRun;

    void cricketer(){
        Scanner sc = new Scanner(System.in);
        try{
            System.out.print("Enter the Name : ");
            name = new StringBuilder(sc.nextLine());

            System.out.print("Enter the run : ");
            run = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter the carrer Runs : ");
            totalRun = sc.nextInt();
            sc.nextLine();

        }
        catch(Exception e){
            System.out.println("Some Thing Went Wrong ");
            System.out.println("Try Again");
        }

    }
    
    void showData(){
        System.out.println("Name :"+name);
        System.out.println("Runs : "+run);
        System.out.println("Carrer Runs : "+totalRun);
    }
}

class t20 extends ipl{
    void cricketer(){
        System.out.println("T20 Player");
        super.cricketer();
    }

    void showData(){
        System.out.println("\n----T20 Player Info----\n");
        super.showData();
    }
}

class test extends ipl{
    void cricketer(){
        System.out.println("Test Player ");
        super.cricketer();
    }
    void showData(){
        System.out.println("\n----Test Player Info ----\n");
        super.showData();;
    }
}
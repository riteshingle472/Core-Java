package Project;

import java.util.Scanner;

public class InheritanceAndPolymorphism {

    public static void main(String[] args) {
        
        cricket c = new cricket();
        IPL ipl = new IPL();
        BCCI bcci = new BCCI();
        
        System.out.println("------------------------------------------------------");
        bcci.BCCI_(c);
        System.out.println("------------------------------------------------------");
        bcci.BCCI_(ipl);
        System.out.println("------------------------------------------------------");

    }
}

class cricket{
    Scanner sc = new Scanner(System.in);

    StringBuilder name;
    StringBuilder teamName;
    StringBuilder player;
    int runs;

    void Info(){
        System.out.println("Enter the Name :");
        name = new StringBuilder(sc.nextLine());
        System.out.println("Enter the Team :");
        teamName = new StringBuilder(sc.nextLine());
        System.out.println("Enter the Player Style :");
        player = new StringBuilder(sc.nextLine());
        System.out.println("Enter the Runs : ");
        runs = sc.nextInt();
    }

    void show(){
        System.out.println("Player Name :"+name);
        System.out.println("Player Team :"+teamName);
        System.out.println("Player Style :"+player);
        System.out.println("Player Runs : "+runs);
        
    }
}

class IPL extends cricket{
    Scanner sc = new Scanner(System.in);

    void Info(){
        
        System.out.println("Enter the Team :");
        name = new StringBuilder(sc.nextLine());
        
        System.out.println("Enter the Runs : ");
        runs = sc.nextInt();
    }

    void show(){
        System.out.println("Player Name :"+name);
        System.out.println("Player Team :"+teamName);
        System.out.println("Player Style :"+player);
        System.out.println("Player Runs : "+runs);
        
    }
}

class Test extends cricket{
    Scanner sc = new Scanner(System.in);

    void Info(){
        
        System.out.println("Enter the Team :");
        name = new StringBuilder(sc.nextLine());
        
        System.out.println("Enter the Runs : ");
        runs = sc.nextInt();
    }

    void show(){
        System.out.println("Player Name :"+name);
        System.out.println("Player Team :"+teamName);
        System.out.println("Player Style :"+player);
        System.out.println("Player Runs : "+runs);
    }
}

class BCCI{
    public void BCCI_(cricket ref){
        ref.Info();
        ref.show();
    }
}
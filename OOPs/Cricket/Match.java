package OOPs.Cricket;

import java.util.*;

public class Match {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Team team = new Team(); // Object class team 1
        team.Data();

        System.out.println("Player Name : "+team.getname());
        System.out.println("Player Team "+team.getteam());
        System.out.println("Player Run : "+team.getrun());
        System.out.println("Player Over : "+team.getover());
        
        System.out.println();  // next line 

        System.out.print("Enter the name : ");
        StringBuilder name = new StringBuilder(sc.nextLine());
        System.out.print("Enter the Team : ");
        StringBuilder teeam = new StringBuilder(sc.nextLine());
        System.out.print("Enter the Run : ");
        int run = sc.nextInt();
        System.out.print("Enter the Over : ");
        float over = sc.nextFloat();

        System.out.println();  //next line

        Team team2 = new Team(name,teeam,run,over); // constructor
        System.out.println("Player Name : "+team2.getname());
        System.out.println("Player Team "+team2.getteam());
        System.out.println("Player Run : "+team2.getrun());
        System.out.println("Player Over : "+team2.getover());

    }
}

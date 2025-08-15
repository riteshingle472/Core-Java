package MultiThreading;

import java.util.Scanner;

public class CreatingThreadUsingRunableMethord {
    public static void main(String[] args) {
        System.out.println("The Main Method Execute / Main Thread ");

        calc c1 = new calc();
        Thread t1 = new Thread(c1);
        mes m1 = new mes();
        Thread t2 = new Thread(m1);
        t1.start();
        t2.start();
    }
}

class calc extends mes implements Runnable {
    Scanner sc = new Scanner(System.in);

    public void run() {
        System.out.println("The Calculation Thread Runs ..........!");
        System.out.println("Enter the First number : ");
        int n1 = sc.nextInt();
        System.out.println("Enter the Second number : ");
        int n2 = sc.nextInt();

        int res = n1 + n2;
        System.out.println("The result is  : " + res);

        System.out.println("Caalculation task is End : ");

    }
}

class mes implements Runnable {
    public void run() {
        System.out.println("The Message Thread runs...........");

        for (int i = 0; i < 10; i++) {
            System.out.println("Men will be men ....!");
        }
        System.out.println("Message Thread End");
    }
}
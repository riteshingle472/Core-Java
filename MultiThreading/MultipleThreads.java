package MultiThreading;

import java.util.Scanner;

public class MultipleThreads {
    public static void main(String[] args) throws Exception  {
        cal t1 = new cal();
        Message t2 = new Message();

        System.out.println("Main Thread .........");
        t1.start();
        // t1.join();
        t2.start();
    }
}

class cal extends Thread {
    Scanner sc = new Scanner(System.in);

    public void run() {
        System.out.println("Cal thread ");
        try {
            Thread.sleep(5000);

            System.out.println("Enter the first number : ");
            int n1 = sc.nextInt();
            System.out.println("Enter the Second number : ");
            int n2 = sc.nextInt();
            int res = n1 + n2;
            System.out.println("The sum of two number is : " + res);
            System.out.println("******************************");
        } catch (Exception e) {
            System.out.println("Error occurse by Sleep method ");
        }

    }
}

class Message extends Thread {
    public void run() {
        try {
            System.out.println("The message Thread is started................ ");
            Thread.sleep(5000);

            for (int i = 0; i < 10; i++) {
                System.out.println("Men will be Men");
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            System.out.println("Error occurse by sleep method");
        }
    }
}
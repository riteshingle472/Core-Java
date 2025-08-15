package MultiThreading;

import java.util.Scanner;

public class UsingSingleRunMethod {
    public static void main(String[] args) {
        System.out.println("Main Method");

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        
        t1.setName("CALC");
        t2.setName("Print");

        t1.start();
        t2.start();
    }
}

class MyThread extends Thread {
    public void run(){
        String Tname = Thread.currentThread().getName();
        if(Tname.equals("CALC")){
            calc();
        }
        else{
            importantMesg();
        }

    }

    public void calc() {
        
        System.out.println("Calculation Started : ");
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number : ");
        int num1 = sc.nextInt();
        System.out.println("Enter the first number : ");
        int num2 = sc.nextInt();

        int res = num1 + num2;
        System.out.println("The Result is : " + res);

        System.out.println("**************************************************");

    }

    public void importantMesg() {
        System.out.println("Imp Mes");
        try {

            for (int i = 0; i < 10; i++) {
                System.out.println("Men will bw men");
                Thread.sleep(2000);
            }
        } catch (Exception e) {
            System.out.println("Error");
        }
    }
}
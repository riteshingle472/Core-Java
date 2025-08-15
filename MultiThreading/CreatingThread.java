package MultiThreading;

public class CreatingThread {
    public static void main(String[] args) {
        System.out.println("Main Thread");
        
        CreateThread ct = new CreateThread();
        ct.start();
    }
}
 class CreateThread extends Thread{
    public void run(){
        System.out.println("Child Thread ");
    }
 }
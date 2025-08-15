package MultiThreading;

public class SynchronizedDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("Main thread");

        Demo d = new Demo();
        Thread t1 = new Thread(d);
        Thread t2 = new Thread(d);
        Thread t3 = new Thread(d);

        t1.setName("Son-1");
        t2.setName("Son-2");
        t3.setName("Son-3");

        t1.start();
        // t1.join();
        t2.start();
        // t2.join();
        t3.start();
        ;
    }

}

class Demo implements Runnable {
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " Has enterd in parking lot");
            Thread.sleep(2000);
            synchronized (this) {
                System.out.println(Thread.currentThread().getName() + " Get into the car");
                Thread.sleep(2000);
                System.out.println(Thread.currentThread().getName() + " Driving the car");
                Thread.sleep(2000);
                System.out.println(Thread.currentThread().getName() + " Parked the car in parking lot");
                System.out.println(Thread.currentThread().getName()+"Thread is End ");
                System.out.println();
            }

        } catch (Exception e) {
            System.out.println("Some Problem");
        }
    }
}
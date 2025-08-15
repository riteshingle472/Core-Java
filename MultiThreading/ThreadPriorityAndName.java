package MultiThreading;

public class ThreadPriorityAndName {
    public static void main(String[] args) {
        System.out.println("Before Thread ....................");
        Thread.currentThread().getName();
       
        System.out.println("The name of thread is : "+Thread.currentThread().getName());
        System.out.println("The Priority Of thread is :"+Thread.currentThread().getPriority());

        System.out.println("================================================");
        
        System.out.println("After the Chaging Thread name & priority ................ ");
        // System.out.println("Current therad is : "+Thread.currentThread());
        Thread t = Thread.currentThread();
        t.setName("Ritesh");
        t.setPriority(1);
        System.out.println("The Thread Name is : "+Thread.currentThread().getName());
        System.out.println("The priority of Thread is : "+Thread.currentThread().getPriority());
    }
}

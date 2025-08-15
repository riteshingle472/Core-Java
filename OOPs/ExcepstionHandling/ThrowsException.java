package OOPs.ExcepstionHandling;

public class ThrowsException {
    public static void main(String[] args) {
        ex obj = new ex();
        try{
            obj.a();
        }
        catch(Exception e){
            System.out.println("Error");
        }
    }
}

class ex{
    void a() throws Exception{ 
        b();
    }
    void b() throws Exception{ 
        int n = 100 , n1 = 0;
        int res  = n/n1;

        System.out.println("Res" +res);
    }
}
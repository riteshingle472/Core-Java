package OOPs.ExcepstionHandling;

public class TryAndCatch {
    public static void main(String[] args) {
        System.out.println("hello user ..! ");
        int num = 10;
        int n = 0;
        int res = 0;
        
        try{
            res = num /n;
            System.out.println("In Try Block");
        }
        catch(Exception e ){
            System.out.println("Something Went Wrong ...!"+e);
            System.out.println("Try Again !....");
        }

        System.out.println(res);

    }
}

package OOPs.ExcepstionHandling;

public class ExceptionAndTryCatch {
    public static void main(String[] args) {
        int n = 100;
        int num = 0;
        String name = null;
        int res = 0;
        int result = 0;

        try{
            res = n/10;
            result = n/name.length();
            System.out.println("Try Block");
        }
        catch(ArithmeticException e){
            System.out.println("Logic Error 7Vi Fail");
        }
        catch(ArrayIndexOutOfBoundsException ae){
            System.out.println("Some Thing Some Thing Wrong");
        }
        catch(Exception e){
            System.out.println("Try Again After some time >>>>>>");
        }
    }
}

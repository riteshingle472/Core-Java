package OOPs.ExcepstionHandling;

public class ExceptionTryAndCatchAndFinally {
    public static void main(String[] args) {
        System.out.println("hello Indori");

        int num = 10;
        int num1 = 0;
        String name = null;
        int res = 0, result = 0;
        int[] arr = {1,2,3,4,5};


        try {
            res = num/num1;
            System.out.println("Result is : "+res);

            result = num /name.length();
        }
        catch(ArithmeticException ae){
            System.out.println("Logic Error . Try again");
        }
        catch(StringIndexOutOfBoundsException se){
            System.out.println("Some thing went wrong : ");
            System.out.println("Try again");
        }
        finally{
            System.out.println("thankyou for time wasting >>!");
        }

        try {
            result = arr[0] * arr[6];
        } catch (Exception e) {
            System.out.println("Error Accurse");
        }
    }
}

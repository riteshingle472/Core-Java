package OOPs.ExcepstionHandling;

public class CreatingOwnException {
    public static void main(String[] args) {
        
        int num = 10 , num1 = 0;
        int res = 0;
        try{
            if(num1 < 0){
                throw new MyException("Sorry");
                
            }
            else{
                res = num / num1;
                System.out.println(res);
            }
        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic Exception Try Again");
        }
    }
}

class MyException extends ArithmeticException{
    public MyException(){}
    public MyException(String msg){
        super(msg);
    }
}
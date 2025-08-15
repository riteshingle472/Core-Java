package Loops;

public class ContinueStatement {
    public static void main(String[] args) {
        int n = 100;
        for(int i=1;i<=n;i++){
            if(i>=33 && i<=59) 
            continue;
            System.out.println(i);
        }
    }
}

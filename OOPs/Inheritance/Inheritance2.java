package OOPs.Inheritance;

public class Inheritance2 {
    public static void main(String[] args) {
        non d = new non();
        non2 d2 = new non2();
        d.println(10, 20);
        d2.print(10, 20);
    }
}

class non{
    int a , b;
    non(){
        System.out.println("Parents class");
    }

    void println(int a,int b){
        this.a = a;
        this.b = b;
    }
}

class non2{
    int a,b;
    non2(){
        System.out.println("Child class");
    }

    void print(int a,int b){
        this.a = a;
        this.b = b;
    }
}
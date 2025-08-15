package OOPs;

public class LambdaExpression {
    public static void main(String[] args) {
        world uae = () -> System.out.println("Habbi bi come to dubai ");
        Mp indori = () -> System.out.println("Poha jallebi paglu indore");
        uae.dubai();
        indori.indore();
    }
}

interface world{
    void dubai();
}
interface Mp {
    void indore();
}
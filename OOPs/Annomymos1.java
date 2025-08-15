package OOPs;

public class Annomymos1 {
    public static void main(String[] args) {
        NON obj = (a) -> System.out.println("hello"+a);  // lambda Expression
        obj.ShowNon(100);

        india mp = () -> System.out.println("Indore ke aable");
        mp.indore();
    }
}

interface NON {
    void ShowNon(int a);
}
interface india{
    void indore();
}
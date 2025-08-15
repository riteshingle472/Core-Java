package IntroductionToAPIs;

//import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
public class ForEachMethod {
    public static void main(String[] args) {
        List<Integer> al = Arrays.asList(1,3,5,6,7,8,5);

        Consumer <Integer> cons = i-> System.out.println(i);

        Consumer<Integer> conss = new Consumer<Integer>() {
            @Override
            public void accept(Integer i){
                System.out.println(i);
            }
        };
        
        al.forEach(conss); // consumer Anonyomus
        al.forEach(cons);//using lambda
    }
}

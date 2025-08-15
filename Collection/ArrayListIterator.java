package Collection;

import java.util.*;

public class ArrayListIterator {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();

        al.add(700);
        al.add(600);
        al.add(500);
        al.add(400);
        al.add(300);
        al.add(200);
        al.add(100);

        System.out.println(al);
        System.out.println("================================================");
        
        Iterator <Integer> itr = al.iterator();

        while(itr.hasNext()){
            Integer Data = itr.next();
            System.out.println(Data);
            if(Data == 500){
                itr.remove();
            }
        }

        System.out.println("=================================================");
        System.out.println("List Iterable ");

        ListIterator <Integer> al1 = al.listIterator(al.size());

        while(al1.hasPrevious()){
            Integer Deta = al1.previous();
            System.out.println(Deta);
            
        }

        System.out.println(al);
    }
}
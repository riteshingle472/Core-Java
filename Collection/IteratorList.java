package Collection;

import java.util.*;

//Iterator use to fetching Data it only work in list type like ArrayList and linked List
public class IteratorList {
    public static void main(String[] args) {
        ArrayList al = new ArrayList();

        al.add(10);
        al.add(2120);
        al.add(120);
        al.add(210);
        al.add(2120);
        al.add(210);

        System.out.println(al);

        
        /*for(int i=0;i<al.size();i++){
            Object o = al.get(i);
            System.out.println(o);          //Normal loop for fetching List Data
        } */       

        System.out.println();
        
        for(Object o : al){
            System.out.println(o);          //For each loop
                                            //for fetching Data
        }

        System.out.println("================================================");


        Iterator itr = al.iterator();         //Iterator 

        while(itr.hasNext()){
            //Integer i = (Integer)al.next();   //printing al data 
            System.out.println(itr.next());
        }

        System.out.println();
        System.out.println(al);
        System.out.println();
        System.out.println("=================================================");

        ListIterator lit = al.listIterator(al.size()); //listIterator working in backword direction

        while(lit.hasPrevious()){
            System.out.println(lit.previous());    //printing Backword
        }

        Iterator <Integer> it = al.iterator();

        while(it.hasNext()){
            Integer Data = it.next();
            System.out.println(Data);
            if(Data == 2120){
                it.remove();
            }
        }

        System.out.println(al);
    }
}

package Collection.Map;

import java.util.*;

import javax.print.DocFlavor.STRING;

public class MapDemo1 {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Ritesh");
        map.put(2, "Raju");
        map.put(3, "Parth");
        map.put(4,"Sharma");
        map.put(5, "Akash");
        map.put(6, "Kalu Don");

        System.out.println(map);

        Set<Map.Entry<Integer , String>> entrie = map.entrySet();
        Iterator<Map.Entry<Integer, String>> iterator = entrie.iterator();

        while(iterator.hasNext()){
            Map.Entry<Integer,String> entry = iterator.next();
            System.out.println("KEY ==> "+entry.getKey()+" VALUE ==> "+entry.getValue());
        }

        for(Integer key : map.keySet()){
            System.out.println(key);
        }
        for(String val : map.values()){
            System.out.println(val);
        }

        map.forEach((k,v)->System.out.println("Key ==> "+k+" Val ==> "+v));
    }
}

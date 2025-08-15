package Collection.Map;

import java.util.*;

public class HashMapJava {
    public static void main(String[] args) {
        HashMap hm = new HashMap<>();

        hm.put(1, "Ritesh");
        hm.put(2, "Shivam");
        hm.put(3, "Sujal");
        hm.put(4, "Lucky");
        hm.put(5, "Yuvraj");
        hm.put(6, "Dacter");

        System.out.println(hm);

        Map<Integer, String> map = new HashMap<>();

        map.put(1, "Ritesh");
        map.put(2, "Shivam");
        map.put(3, "Sujal");
        map.put(4, "Lucky");
        map.put(5, "Yuvraj");
        map.put(6, "Dacter");

        Set<Map.Entry<Integer ,String>> entry = map.entrySet();
        Iterator<Map.Entry<Integer, String>> itr = entry.iterator();

        while(itr.hasNext()){
            Map.Entry<Integer,String> entries = itr.next();
            System.out.println("Key => "+entries.getKey()+"         Val => "+entries.getValue());
        }

        for(Integer key : map.keySet())
        {
            System.out.println(key);
        }

        for(String val : map.values()){
            System.out.println(val);
        }
    }
}

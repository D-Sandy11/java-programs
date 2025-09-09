import java.util.*;

class MapExample{
    public static void main(String args[]){
        Map<String, Integer> map=new HashMap<>();
        map.put("Apple", 1);
        map.put("Banana", 2);
        map.put("Cherry", 3);
        map.put("Date", 4);
        map.put("Elderberry", 5);
        map.put("Fig", 6);
        map.put("Grape", 7);
        map.put("Honeydew", 8);

        System.out.println("Map" + map);

        for(String key:map.keySet()){
            System.out.println("Key: " + key + ", Value: " + map.get(key));
        }
    }
}
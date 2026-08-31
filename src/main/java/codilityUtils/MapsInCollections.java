package codilityUtils;

import java.util.*;

public class MapsInCollections {

        public static void main(String[] args) {
            Map<String, String> map1 = new HashMap<>();
            map1.put("key1", "value1");
            map1.put("key2", "value2");
            map1.put("key3", "value3");
            map1.put("key4", "value4");

            System.out.println(map1.get("key1")); // Output: value1
            System.out.println(map1.get("key2")); // Output: value2
            System.out.println("Keys=======>"+map1.keySet());
            System.out.println("Values ==============>"+map1.values());
            System.out.println("Entry set========>"+map1.entrySet());
            for (String key : map1.keySet()){
                System.out.println("Key: " + key + ", Value: " + map1.get(key));
            }

            System.out.println("Printing with rntryset");
            for (Map.Entry<String, String> entry : map1.entrySet()){
                System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
            }
        }
}

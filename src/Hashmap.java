import java.util.HashMap;

public class Hashmap {
    public static void main(String[] args){
        HashMap<Integer,String> map = new HashMap<>();

//        To Put Values in the map
        map.put(1,"Ayan Ali");

//        To check if a key exists
        System.out.println(map.containsKey(1));
        System.out.println(map.containsKey(2));

//        To check if a value exists
        System.out.println(map.containsValue("Ayan"));

    }
}

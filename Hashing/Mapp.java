import java.util.HashMap;

public class Mapp {

    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        map.put("One",1);
        map.put("Two",2);

        System.out.println("Map after adding elements: "+map);

        System.out.println(map.get("One"));
        System.out.println(map.get("Two"));



    }
}

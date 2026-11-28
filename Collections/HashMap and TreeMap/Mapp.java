import java.util.HashMap;

public class Mapp {

    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();


        // put()
        map.put("One",1);
        map.put("Two",2);
        map.put("Three",3);
        map.put("Four",4);

        System.out.println("Map after adding elements: "+map);


        // get()
        System.out.println(map.get("One"));
        System.out.println(map.get("Two"));


        // containskey() and containsValue()
        System.out.println("Does key - 4 exists in the map : "+map.containsKey("Four"));
        System.out.println("Does value - 2 present in the map "+map.containsValue(2));

        System.out.println("Does key - 5 present in the map "+map.containsKey("Five"));

        System.out.println("Does value - 5 present in the map "+map.containsValue(5));

        // size()
        System.out.println("Size of map: "+map.size());


        // isEmpty()
        System.out.println("isEmpty : "+map.isEmpty());

    }
}

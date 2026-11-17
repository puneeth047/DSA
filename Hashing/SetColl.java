import java.util.*;
import java.util.HashSet;
import java.util.Iterator;

public class SetColl {

    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        // add() method
        set.add(10);
        set.add(20);
        set.add(30);
        System.out.println("Set : "+set);

        for (int num : set) {
            System.out.println(num);
        }

        HashSet<String> hs = new HashSet<>();
        hs.add("Norway");
        hs.add("Maldives");
        hs.add("Mauritius");

        System.out.println("HashSet : " + hs);

        // remove() method

        hs.remove("Mauritius");

        System.out.println("\nHashSet after removing mauritius : " + hs);


        // clear() method
        System.out.println("\nBefore clearing hs: "+hs);
        hs.clear();
        System.out.println("\nAfter clearing hs: ");

        //isEmpty() method

        System.out.println("\nAfter clearing hs (isEmpty): "+hs.isEmpty());

        // size() method

        System.out.println("\nhashset-1 : ");

        for(int num : set){
            System.out.println(num);
        }
        System.out.println("Size of Hashset-1 : "+set.size());


        // contains() method
        HashSet<Integer> set2 = new HashSet<>();
        set2.add(1);
        set2.add(2);
        set2.add(3);
        System.out.println("\nhashset-1 : "+set);

        System.out.println("does 10 present in hashset 1: "+set.contains(10));
        System.out.println("does 10 present in hashset 1 (parameter: set2): "+set.contains(set2));


        // iterator() method
        System.out.println("Set1 elements using iterator method: ");
        Iterator<Integer> i = set.iterator();
        while(i.hasNext()){
            System.out.println(i.next()+" ");
        }
        //copying set elements to another set and clone() method
        // type cast - (HashSet) or (HashSet<Type>) , Type-Integer, String...
        HashSet<Integer> s3 = new HashSet<>(set2);
        HashSet<Integer> s4 = new HashSet<>();

        s4 = (HashSet)set.clone();

        System.out.println("set1 : "+set);

        System.out.println("s4 = set1.clone() : "+s4);
        System.out.println("Set2 : "+set2);

        System.out.println("set2 Clone : "+s3);


    }
}

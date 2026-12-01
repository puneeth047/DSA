package LinkedList;
import java.util.*;
public class Methods {
    public static void main(String[] args){
        LinkedList<Integer> list =  new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println("List - "+list);

        System.out.println("size of linkedlist : "+list.size());

        System.out.println("List - "+list);
        System.out.println("After removing 30: "+list.remove(2));
        System.out.println("List - "+list);

        System.out.println("Get at ind 2 : "+list.get(2));

    }
}

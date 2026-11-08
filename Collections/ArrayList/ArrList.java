package ArrayList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ArrList {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> Alist = new ArrayList<>();
//        Collection<Integer> Clist = new ArrayList<>();

        // add - method
        list.add(1);
        list.add(2);
        list.add(3);

        Alist.add(4);
        Alist.add(5);
        list.addAll(Alist);
        list.add(5,6);
        list.add(6,7);

        System.out.println("list: "+list);


        // clear - method
        Alist.clear();
        System.out.println("\n After clearing Alist: "+Alist);


        // clone - method
        List<Integer> clonelist = new ArrayList<>();
        clonelist = (List<Integer>) list.clone();

        // contains - method

        System.out.println("\n Is 2 present in the list: "+list.contains(2));

        // get(index)
        System.out.println("\n element at 6th index "+list.get(6));

    }
}

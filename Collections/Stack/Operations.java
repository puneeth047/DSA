package Stack;
import java.util.*;
public class Operations {
    public static void main(String[] args){
        // main operations - pop,push,peek,empty,size,search
        Stack<Integer> st = new Stack<>();

        // push()
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);

        System.out.println("Stack - "+st);

        // pop() - pops last entered element
        System.out.println("Popped element:  "+st.pop());

        // peek() - to display top element
        System.out.println("Stack - "+st);
        System.out.println("Top most element : "+st.peek());

        // isEmpty() - checks stack is empty or not , if it is empty - true otherwise false
        System.out.println("Stack - "+st);
        System.out.println("Is the stack is empty? - "+st.isEmpty());

        // size() -  actual number of elements
        System.out.println("Stack - "+st);
        System.out.println("Stack size - "+st.size());

        // search() - return element index from top otherwise -1
        System.out.println("Stack - "+st);
        System.out.println("Does Stack contains 10 - "+st.search(10));


    }

}

package Stack;
import java.util.*;
public class Methods {
    public static void main(String[] args){
        Stack<Integer> st = new Stack<>();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println("Stack : "+st);

        st.pop();
        st.pop();

        System.out.println("Stack after 2 pop operation: "+st);

        System.out.println("Stack top element : "+st.peek());
        System.out.println("Is Stack empty : "+st.isEmpty());

        System.out.println("Does Stack have 30  : "+st.contains(30));

        System.out.println("Stack size : "+st.size());

        st.

        


    }
}

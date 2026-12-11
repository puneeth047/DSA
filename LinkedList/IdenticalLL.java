package LinkedList;
import java.util.*;
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
    }
}
public class IdenticalLL {
    public static void main(String[] args){
        Node head1 =    firstList();
        Node head2 =    Secondlist();
        System.out.println("Identical LL: "+areIdentical(head1,head2));
    }
    public static boolean areIdentical(Node head1, Node head2) {
        // code here
        Node temp1 = head1;
        Node temp2 = head2;

        if(temp1.next==null && temp2.next==null && temp1.data==temp2.data){ // single node check if they are identica;
            return true;
        }
        if(temp1.next==null || temp2.next==null){ // only one node(List-1) with more than one node(List-2)
            return false;
        }

        while(temp1!=null && temp2!=null){
            if(temp1.data!=temp2.data){
                return false;
            }
            temp1 = temp1.next;
            temp2 = temp2.next;

        }
        return true;
    }
    public static Node firstList(){
        Scanner sc = new Scanner(System.in);
        int n1;
        System.out.println("Enter number of elements for list 1: ");
        n1 = sc.nextInt();
        System.out.println("Enter head of list 1: ");
        int temp = sc.nextInt();
        Node head1 = new Node(temp);
        Node ptr = head1;
        System.out.println("Enter remaining elements: ");

        for(int i=1;i<n1;i++){
            ptr.next = new Node(sc.nextInt());
            ptr = ptr.next;
        }


        return head1;
    }
    public static Node Secondlist(){
        Scanner sc = new Scanner(System.in);
        int n2;
        System.out.println("Enter number of elements for list 2: ");
        n2 = sc.nextInt();
        System.out.println("Enter head of list 2: ");
        int temp = sc.nextInt();
        Node head2 = new Node(temp);
        Node ptr = head2;
        System.out.println("Enter remaining elements: ");

        for(int i=1;i<n2;i++){
            ptr.next = new Node(sc.nextInt());
            ptr = ptr.next;
        }


        return head2;
    }
}

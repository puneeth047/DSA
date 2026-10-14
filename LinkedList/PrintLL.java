import java.util.*;
class Node{
    int data;
    Node next;
    Node(int new_data){
        this.data = new_data;
        this.next = null;
    }
}

public class PrintLL{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node head = new Node(1);
        int num;
        Node temp = head;

        System.out.println("Enter number of n: ");
        int n = sc.nextInt();
        System.out.println("Enter "+ n +" values : ");
        for(int i=0;i<n-1;i++){
            num = sc.nextInt();
            temp.next = new Node(num);
            temp = temp.next;
        }
        temp = head;
        for(int i=0;i<n-1;i++){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
    }
}
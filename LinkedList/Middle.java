import java.util.Scanner;
class Node{
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Middle {
    public static void main(String[] args){
        System.out.print("Enter number of elements: ");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.print("Enter array elements to convert into linked list: ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        Node h = head(arr,n);
        mid(h);

    }
    public static Node head(int[] arr,int n){
        Node head = new Node(arr[0]);
        Node temp = head;
        for(int i=1;i<n;i++){
            temp.next = new Node(arr[i]);
            temp = temp.next;

        }
        return head;
    }
    public  static void  mid(Node head){
        if(head==null){
            return ;
        }
        int n=0,cnt=1;
        Node temp=head;
        while(temp!=null){
            n++;
            temp=temp.next;
        }
        temp=head;
        while(cnt!=(n/2 + 1)){
            temp=temp.next;
            cnt++;

        }
        System.out.println("Middle Element is : "+temp.data);
    }
}
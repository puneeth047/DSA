import java.util.Scanner;

class MiddleNode {
    int data;
    MiddleNode next;

    public MiddleNode(int data) {
        this.data = data;
    }
}

public class Middle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("The list must contain at least one element.");
            return;
        }

        int[] arr = new int[n];
        System.out.print("Enter array elements to convert into linked list: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        MiddleNode head = buildList(arr);
        mid(head);
    }

    public static MiddleNode buildList(int[] arr) {
        MiddleNode head = new MiddleNode(arr[0]);
        MiddleNode temp = head;

        for (int i = 1; i < arr.length; i++) {
            temp.next = new MiddleNode(arr[i]);
            temp = temp.next;
        }

        return head;
    }

    public static void mid(MiddleNode head) {
        MiddleNode slow = head;
        MiddleNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        System.out.println("Middle Element is: " + slow.data);
    }
}
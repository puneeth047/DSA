import java.util.Scanner;


class PrintNode {
    int data;
    PrintNode next;

    PrintNode(int data) {
        this.data = data;
    }
}

public class PrintLL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("The list is empty.");
            return;
        }

        System.out.println("Enter " + n + " values:");
        PrintNode head = new PrintNode(sc.nextInt());
        PrintNode temp = head;

        for (int i = 1; i < n; i++) {
            temp.next = new PrintNode(sc.nextInt());
            temp = temp.next;
        }

        temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
import java.util.*;

class Node {
    int data;
    Node next;
    Node bottom;

    Node(int value) {
        data = value;
        next = null;
        bottom = null;
    }
}

class Solution {
    public static Node flatten(Node root) {
        ArrayList<Integer> values = new ArrayList<>();

        Node horizontal = root;
        while (horizontal != null) {
            Node vertical = horizontal;
            while (vertical != null) {
                values.add(vertical.data);
                vertical = vertical.bottom;
            }
            horizontal = horizontal.next;
        }

        Collections.sort(values);

        Node dummy = new Node(0);
        Node tail = dummy;
        for (int value : values) {
            tail.bottom = new Node(value);
            tail = tail.bottom;
        }

        return dummy.bottom;
    }
}

public class mergeKsortedlist {
    public static Node buildList(int[][] lists) {
        Node dummy = new Node(0);
        Node horizontalTail = dummy;

        for (int[] arr : lists) {
            Node verticalHead = null;
            Node verticalTail = null;

            for (int value : arr) {
                Node node = new Node(value);
                if (verticalHead == null) {
                    verticalHead = node;
                } else {
                    verticalTail.bottom = node;
                }
                verticalTail = node;
            }

            horizontalTail.next = verticalHead;
            horizontalTail = horizontalTail.next;
        }

        return dummy.next;
    }

    public static void printFlattened(Node head) {
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.bottom;
        }
    }

    public static void main(String[] args) {
        int[][] lists = {
                {5, 7, 8, 30},
                {10, 20},
                {19, 22, 50},
                {28, 35, 40, 45}
        };

        Node root = buildList(lists);
        Node head = new Solution().flatten(root);
        printFlattened(head);
    }
}
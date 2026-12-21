// Print a Linked List.

public class _1PrintLL {
    static class Node {
        int data;
        Node next;

        // Constructor
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static void printLinkedList(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("None");
    }

    public static void main(String[] args) {

        // Creating the linked list
        Node head = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        // Linking the nodes
        head.next = second;
        second.next = third;

        // Printing the linked list
        printLinkedList(head);
    }
}

package Doubly_LL;

public class After_given_pos {
    static class Node{
        int data;
        Node next;
        Node prev;

        Node(){
            this.data = 0;
            this.next = null;
            this.prev = null;

        }
        Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }

public static Node AddFirst(Node head , int data){
            
            
                Node newNode = new Node(data);

                if(head == null){
                    return newNode;
                }
                newNode.next = head;
                head.prev = newNode;
                head = newNode;
            return head;
}
        
public static Node AddPosition(Node head, int data, int pos) {

    Node newNode = new Node(data);

    // Insert at beginning
    if (pos == 1) {
        newNode.next = head;

        if (head != null) {
            head.prev = newNode;
        }

        return newNode;
    }

    Node temp = head;

    // Reach the node before the required position
    for (int i = 1; i < pos - 1 && temp != null; i++) {
        temp = temp.next;
    }

    // Invalid position
    if (temp == null) {
        System.out.println("Invalid position");
        return head;
    }

    // Insert at end or middle
    newNode.next = temp.next;
    newNode.prev = temp;

    if (temp.next != null) {
        temp.next.prev = newNode;
    }

    temp.next = newNode;

    return head;
}public static void main(String[] args) {

    Node head = null;

    // Insert elements at beginning
    head = AddFirst(head, 10);
    head = AddFirst(head, 20);
    head = AddFirst(head, 30);
    head = AddFirst(head, 40);

    // Insert 99 at position 3
    head = AddPosition(head, 78, 3);

    // Forward Traversal
    System.out.println("Forward Traversal:");

    Node temp = head;

    while (temp != null) {
        System.out.print(temp.data + " <=> ");
        temp = temp.next;
    }

    System.out.println("NULL");


    }
    
}
}

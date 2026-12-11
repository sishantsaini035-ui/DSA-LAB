package Doubly_LL;


public class Addfirst_and_last {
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
public static void main(String[] args) {
    Node head = null;
// insert an element
    head = AddFirst(head , 10);
    head = AddFirst(head , 20);
    head = AddFirst(head , 30);

    //forward traverse
    Node temp = head;
    while(temp != null){
        System.out.print(temp.data + " => ");
        temp = temp.next;
    }
        System.out.println("null");
    

    // Backward Traversal
    temp = head;

    while(temp.next != null) {
        temp = temp.next;
        
    }
    

    while(temp != null) {
        System.out.print(temp.data + " => ");
        temp = temp.prev;
    }
    System.out.println("null");

    }
}



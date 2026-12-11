package Doubly_LL;

import java.util.Scanner;

class Both_Direction{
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
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("enter your size: ");
            int n = sc.nextInt();

            Node head = null , prev = null;
            for(int i = 1 ; i <= n ; i++){
                //create a new node
            Node newNode = new Node();
            newNode.data = i * 10; newNode.next = null;
            newNode.prev = null;
            // check if head is already exist , if not make the head as curr none
            if(head == null){
                head = newNode;
                prev = newNode;
            }else{
                newNode.prev = prev;
                prev.next = newNode;
                prev = newNode;
            }
            }
             Node temp = head;

while(temp != null) {
    System.out.println(temp.data + " ");
    temp = temp.next;
        }
        temp = prev;

while(temp != null) {
    System.out.print(temp.data + " ");
    temp = temp.prev;
}

       


    }
}
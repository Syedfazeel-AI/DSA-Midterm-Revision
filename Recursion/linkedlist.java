package Recursion;

public class linkedlist {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    void printlist(Node head){
        if (head == null){
            return ;
        }
        
        printlist(head.next);
        System.out.println(head.data);
    }

    public static void main(String[] args) {
        linkedlist list = new linkedlist();
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        list.printlist(head);
    }
}

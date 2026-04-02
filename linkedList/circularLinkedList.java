class Node{
    int data;
    Node next;

    Node(int val){
        this.data=val;
        this.next=null;
    }
}

public class circularLinkedList {
    public static void printLinkedList(Node head){
        Node curr = head;
        do {
            System.out.print(curr.data+" -> ");
            curr=curr.next;
        } while(curr != head);
        System.out.print("(back to " + head.data + ")");
    }
    public static void main(String[] args){
        Node n1= new Node(10);
        Node n2=new Node(20);
        Node n3=new Node(30);
        Node n4=new Node(40);

        n1.next = n2;
        n2.next=n3;
        n3.next=n4;
        n4.next=n1;
        printLinkedList(n1);
    }
}
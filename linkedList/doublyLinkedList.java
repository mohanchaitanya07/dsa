class Node{
    int data;
    Node next;
    Node prev;

    Node(int val){
        this.data=val;
        this.next=null;
        this.prev=null;
    }
}

public class doublyLinkedList {
    public static void printLinkedList(Node n1){
    Node curr = n1;
    while(curr!=null){
        System.out.print(curr.data+" -> ");
        curr=curr.next;
    }
    }

    public static void printLinkedListReverse(Node n4){
        Node curr = n4;
        while(curr!=null){
            System.out.print(curr.data+" -> ");
            curr=curr.prev;
        }
    }
    public static void main(String[] args){
        Node n1= new Node(10);
        Node n2=new Node(20);
        Node n3=new Node(30);
        Node n4=new Node(40);

        n1.next = n2;
        n2.next=n3;
        n3.next=n4;

        n4.prev= n3;
        n3.prev=n2;
        n2.prev=n1;
    
        System.out.print("Forward:  ");
        printLinkedList(n1);
        System.out.println("null");
        System.out.print("Reverse:  ");
        printLinkedListReverse(n4);
        System.out.println("null");
    }
}
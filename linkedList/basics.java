class Node{
    int data;
    Node next;

    Node(int val){
        this.data=val;
        this.next=null;
    }
}

public class basics {
    public static void printLinkedList(Node n1){
        Node curr = n1;
        while(curr!=null){
            System.out.print(curr.data+" -> ");
            curr=curr.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args){
        Node n1= new Node(10);
        Node n2=new Node(20);
        Node n3=new Node(30);
        Node n4=new Node(40);

        n1.next = n2;
        n2.next=n3;
        n3.next=n4;
        printLinkedList(n1);
    }
}
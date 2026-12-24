package linklist;

public class Main {
    Node head;

    public static void main(String[] args) {
        Main list = new Main();

        list.insertAtHead(20);
        list.insertAtHead(10);
        list.insertAtHead(5);

        Node current = list.head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
    void insertAtHead(int data ){
    Node newNode=new Node(data);
    newNode.next=head;
    head=newNode;
    }
}
class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
    }
}

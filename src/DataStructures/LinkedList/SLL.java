package DataStructures.LinkedList;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class SLL {
    Node head;

    SLL(){
        head = null;
    }

    void insertAtHead(int val){
        Node n = new Node(val);
        n.next = head;
        head = n;
    }
    void insertAtTail(int val){
        Node n = new Node(val);

        // If list is empty
        if(head == null){
            head = n;
            return;
        }

        Node temp = head;

        // Traverse to the last node
        while(temp.next != null){
            temp = temp.next;
        }

        // Attach new node at the end
        temp.next = n;

    }
    void insertAtPos(int val,int pos){
        Node newNode = new Node(val);

        // Insert at first position
        if (pos == 1) {
            newNode.next = head;
            head = newNode;
            return;
        }
        Node temp = head;

        // Traverse to (pos-1) node
        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Position out of range");
            return;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("Null");
    }
}
class Driver{
    public static void main(String[] args) {
        SLL sll=new SLL();
        sll.insertAtHead(10);
        sll.insertAtHead(20);
        sll.insertAtHead(30);
        sll.insertAtHead(40);
        sll.display();
        sll.insertAtTail(80);
        sll.display();
        sll.insertAtPos(10,1);
        sll.insertAtPos(20,2);
        sll.insertAtPos(15,2);
        sll.display();

    }
}
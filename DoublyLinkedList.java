// create node 
class Node {
    int data;
    Node prev;
    Node next;

    public Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

// Main class
public class DoublyLinkedList {
    Node head = null;
    Node tail = null;

    // Add in the End method 
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // print the list method
    public void printList() {
        Node temp = head;
        System.out.print("My DLL: ");
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    
    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();

 
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        list.printList();
    } 

} 

public class Main{

 static class Node{
int data;
Node next;

public Node(int data){
this.data = data;
this.next = null;

}

}

// terversal 

public static void printList(Node head){
Node curr = head;
while(curr != null){
System.out.println(curr.data+"->");
curr = curr.next;
}
System.out.println("Null");

}


//Insert
public static Node insertAtHead(Node head , int data){

Node newNode = new Node(data);
newNode.next = head;
head = newNode;
return head;
}
public static void main(String[] args){
Node head = null;
head = insertAtHead(head,30);
head = insertAtHead(head,20);
head = insertAtHead(head,10);
System.out.println("This is my Node");
printList(head);
}
}
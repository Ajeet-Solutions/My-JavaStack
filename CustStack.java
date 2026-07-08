public class CustStack{

private int[] arr;
private int[] top;
private int[] capacity;

public CustStack(int size){

this.capacity = size;
this.arr = new int[capacity];
this.top = -1;
}

public void push(int x){
if(top == capacity -1){
System.out.println("Stack OverFlow");
return;
}
arr[++top] = x;
}

public int peek(){
if(top == -1){
System.out.println("Stack is empty");
return -1;
}
return arr[top];
}
public static void main(String[] args){
CustStack stack = new CustStack(4);
stack.push(10);
stack.push(20);
stack.push(30);
stack.push(40);


System.out.println(stack.peek());

}

}
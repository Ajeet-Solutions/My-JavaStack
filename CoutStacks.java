public class CoutStacks {
    // These are the class variables (the blueprint of our stack)
    private int[] arr;       // Array to store the stack elements
    private int top;         // Pointer to track the index of the top element
    private int capecity;    // Maximum limit of the stack

    // Constructor to initialize the stack
    public CoutStacks(int size) {
        this.capecity = size;             // Set the stack size
        this.arr = new int[capecity];     // Create an array of that size
        this.top = -1;                    // Set top to -1 (empty state)
    }

    // Method to add an item to the stack
    public void push(int x) {
        // Check if stack is full (Overflow condition)
        if (top == capecity - 1) {
            System.out.println("Stack Overflow!");
            return; // Stop the method
        }
        // Increment top and add the value
        arr[++top] = x; 
        System.out.println("Pushed: " + x);
    }

    // Method to remove the top item
    public int pop() {
        // Check if stack is empty (Underflow condition)
        if (top == -1) {
            System.out.println("Stack Underflow ");
            return -1; // Return -1 as error
        }
        // Store the top value, then move the top pointer down
        int popvalue = arr[top]; 
        top--;                   
        return popvalue;         // Return the removed value
    }

    // Method to look at the top item without removing it
    public int peek() {
        // Check if the stack is empty
        if (top == -1) {
            System.out.println("Stack is Empty :");
            return -1;
        }
        // Simply return the top element
        return arr[top]; 
    }

    // The main method to test the code
    public static void main(String[] args) {
        CoutStacks stack = new CoutStacks(4); // Create a stack of size 4
        stack.push(10); // Adding elements
        stack.push(20);
        stack.push(30);
        stack.push(40);
       
        System.out.println("pop value :" + stack.pop()); // Removing last added value

        System.out.println("Stack show : " + stack.peek()); // Showing the new top
    }
}
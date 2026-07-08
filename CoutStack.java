public class CoutStacks {
    private int[] arr;
    private int top;
    private int capecity;

    public CoutStacks(int size) {
        this.capecity = size;
        this.arr = new int[capecity];
        this.top = -1;
    }

    public void push(int x) {
        // Sahi Check: Kya stack full ho chuka hai?
        if (top == capecity - 1) {
            System.out.println("Stack Overflow!");
            return;
        }
        // Value add karna
        arr[++top] = x;
        System.out.println("Pushed: " + x);
    }

    public int peek() {
        if (top == -1) {
            System.out.println("Stack is Empty :");
            return -1;
        }
        return arr[top];
    }

    public static void main(String[] args) {
        CoutStacks stack = new CoutStacks(4);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Stack show : " + stack.peek());
    }
}
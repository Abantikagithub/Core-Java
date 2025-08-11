// Custom Exceptions for Overflow and Underflow
class StackOverflowException extends Exception {
    public StackOverflowException(String message) {
        super(message);
    }
}

class StackUnderflowException extends Exception {
    public StackUnderflowException(String message) {
        super(message);
    }
}

// Generic GSTACK Class
public class GSTACK<T> {
    private int stackPointer;
    private Object[] stackData;
    private int stackSize;

    // Default Constructor
    public GSTACK() {
        this.stackSize = 10;
        this.stackData = new Object[stackSize];
        this.stackPointer = 0;
    }

    // Parameterized Constructor
    public GSTACK(int size) {
        this.stackSize = size;
        this.stackData = new Object[stackSize];
        this.stackPointer = 0;
    }

    // Push Method
    public synchronized void push(T data) throws StackOverflowException {
        if (isFull()) {
            throw new StackOverflowException("Stack Overflow");
        }
        stackData[stackPointer++] = data;
    }

    // Pop Method
    @SuppressWarnings("unchecked")
    public synchronized T pop() throws StackUnderflowException {
        if (isEmpty()) {
            throw new StackUnderflowException("Stack Underflow");
        }
        return (T) stackData[--stackPointer];
    }

    // Print Stack Contents
    public synchronized void print() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < stackPointer; i++) {
            sb.append(stackData[i]);
            if (i < stackPointer - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        System.out.println(sb.toString());
    }

    // Check if Stack is Empty
    public boolean isEmpty() {
        return stackPointer == 0;
    }

    // Check if Stack is Full
    public boolean isFull() {
        return stackPointer == stackSize;
    }

    public static void main(String[] args) {
        try {
            GSTACK<Integer> stack = new GSTACK<>(5);
            stack.push(1);
            stack.push(2);
            stack.push(3);
            stack.print();
            System.out.println("Popped: " + stack.pop());
            stack.print();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

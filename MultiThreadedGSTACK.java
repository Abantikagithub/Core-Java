import java.util.Random;

// Push Thread Class
class PushThread implements Runnable {
    private GSTACK<Integer> stack;
    private static final int MAX_PUSH = 10;

    public PushThread(GSTACK<Integer> stack) {
        this.stack = stack;
    }

    @Override
    public void run() {
        Random random = new Random();
        for (int i = 0; i < MAX_PUSH; i++) {
            try {
                int value = random.nextInt(100);
                stack.push(value);
                System.out.println("Pushed: " + value);
                Thread.yield();
            } catch (StackOverflowException e) {
                System.out.println(e.getMessage());
            }
        }
        stack.print();
        System.out.println("Push Thread exiting.");
    }
}

// Pop Thread Class
class PopThread implements Runnable {
    private GSTACK<Integer> stack;
    private static final int MAX_POP = 10;

    public PopThread(GSTACK<Integer> stack) {
        this.stack = stack;
    }

    @Override
    public void run() {
        for (int i = 0; i < MAX_POP; i++) {
            try {
                int value = stack.pop();
                System.out.println("Popped: " + value);
                Thread.yield();
            } catch (StackUnderflowException e) {
                System.out.println(e.getMessage());
            }
        }
        stack.print();
        System.out.println("Pop Thread exiting.");
    }
}

// Main Class
public class MultiThreadedGSTACK {
    public static void main(String[] args) throws InterruptedException {
        int MAX_SZ = 5;
        GSTACK<Integer> stack = new GSTACK<>(MAX_SZ);

        Thread pushThread = new Thread(new PushThread(stack));
        Thread popThread = new Thread(new PopThread(stack));

        pushThread.start();
        popThread.start();

        pushThread.join();
        popThread.join();

        System.out.println("Main thread exiting.");
    }
}


import java.util.*;
public class InbuiltExamples{
    public static void main(String[] args) {
        // Stack<Integer> stack = new Stack<>();
        // stack.push(34);
        // stack.push(45);
        // stack.push(37);
        // stack.push(3);
        // stack.push(9);

        // System.out.println(stack.pop());
        // System.out.println(stack.pop());
        // System.out.println(stack.pop());
        // System.out.println(stack.pop());
        // System.out.println(stack.pop()); 

        // Queue<Integer> queue = new LinkedList<>();
        // queue.add(5);
        // queue.add(7);
        // queue.add(9);
        // queue.add(1);
        // queue.add(18);

        // System.out.println(queue.peek());
        // queue.remove();
        // System.out.println(queue);

        Deque<Integer> deque = new ArrayDeque<>();
        deque.add(5);
        deque.add(2);
        deque.add(7);
        deque.add(18);

        System.out.println(deque.getLast());
        System.out.println(deque.remove());

    }
}
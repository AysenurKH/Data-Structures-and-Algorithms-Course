import java.util.LinkedList;
import java.util.Queue;

public class StackWithTwoQueues {


    // Queue = A line of items
    // Linked List = A chain of nodes

    Queue<Object> queueOne = new LinkedList<>();
    Queue<Object> queueTwo = new LinkedList<>();

    // O(n)
    public void push(Object x) {

        // adding it to q2 temporarily. q2 -> temporary storage during push
        queueTwo.add(x);

        // after this, q2 holds the correct stack
        while (!queueOne.isEmpty()) {
            Object removedItem = queueOne.remove();
            queueTwo.add(removedItem);
        }


        // swapping q1 and q2 to make sure q1 is the main one (active stack)
        Queue<Object> temporary = queueOne;
        queueOne = queueTwo;
        queueTwo = temporary;

    }

    // O(1)
    public Object pop() {

        if (queueOne.isEmpty()) {
            System.out.println("Stack (QueueOne) is empty, nothing to pop. Trying to pop -> Underflow");
        }

        Object removedItem = queueOne.remove();
        return removedItem;
    }

    public Object top(){
        if (queueOne.isEmpty()){
            System.out.println("Stack(q1) is empty, nothing at the top of the stack!");
            throw new RuntimeException("Stack empty");
        } else {
            return queueOne.peek();
        }
    }

    public int size(){
        return queueOne.size();
    }


}

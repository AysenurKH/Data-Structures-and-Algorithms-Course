import java.util.Stack;

public class QueueWithOneStack {

    private Stack<Object> stack = new Stack<>();

    public void enqueue(Object x){
        stack.push(x);
    }

    public Object dequeue(){

        /*
        Queues = FIFO
        Stacks = LIFO

        When dequeuing a queue we remove the OLDEST element, however with a stack we can access
        only the TOP element (the newest). The bottom element in the stack is the HEAD of the queue (the OLDEST element in the queue).

       Removing the bottom element in the stack will be correct dequeuing of a queue.

       |  Item 3  |     |          |
       |  Item 2  |     |  Item 3  |
       |  Item 1  |     |  Item 2  |
       |__________|     |__________|

       We want to get Item 1 which is the oldest item in the stack/queue. In order to access it we have to first remove Item 3, then
       remove Item 2. Then we get rid of Item 1 (dequeue it) and then place back Item 2 and lastly place back Iten 3.

         */

        if (stack.isEmpty()){
            System.out.println("Queue (stack) is empty. Trying to remove items --> Underflow");
        }

        // With only one element (the base case for recursion):
        if (stack.size() == 1) {
            Object bottomElement = stack.pop();
            // dequeue() in queues remove AND RETURN the oldest element, this way the caller knows what was removed.
            // therefore we return the oldest element after removing it.
            return bottomElement;
        }

        // Temporary removal of the items that are NOT the oldest item to get them out of the way while we try to reach the
        // bottom item: ( like removing item 3, and item 2 from the drawing above)
        Object item = stack.pop();

        /*
        In the first call, as soon as we reach and run this line then CALL 1 pauses.
        Now CALL 1 is waiting for the recursive call to finish and return something.
        We enter CALL 2, if stack has more than 1 element, the top element is popped and we reach here again.
        This line runs and CALL 2 is not waiting...
        CALL 3...
        CALL 4...

        .
        .
        .

        BASE CALL (CALL 3 - drawing): Now we have the base case where there is only ONE element in the stack.
        We pop that (stack is now empty) and return it to the upper calls. BASE CALL returns the OLDEST ITEM.

        ----

        CALL 1 waits for CALL 2
        CALL 2 waits for CALL 3
        .
        .
        BASE CALL finds the answer
        BASE CALL gives answer to 3
        .
        .
        CALL 3 gives answer to CALL 2
        CALL 2 gives answer to CALL 1
        CALL 1 gives answer to caller

        Each call level stores the "answer" (the oldest item) temporarily in "result" which is same.

        result variable is the final item (the oldest item) that we remove from the bottom during the base call.
        The one that we actually want to remove from the queue/stack.
         */
        Object result = dequeue();

        // This is where we push back the temporarily popped items:
        stack.push(item);
        return result;
    }

    public Object front(){
        if (stack.isEmpty()){
            System.out.println("Queue (s1) is empty, nothing in the front!");
            throw new RuntimeException("Queue is empty");
        } else {
            return stack.peek();
        }
    }

    public int size(){
        return stack.size();
    }




}

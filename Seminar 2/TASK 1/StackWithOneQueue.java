import java.util.LinkedList;
import java.util.Queue;

public class StackWithOneQueue {

    Queue<Object> queue = new LinkedList<>();

    /*
    The queue removes the oldest item.
    The stack removes the newerst item.
    Rearrange the elements in the queue so the newest one is always in the removal end/head of the queue.
    The head/removal end of the queue is always the top of the stack.
     */

    public void push(Object x) {
        queue.add(x);

        int queueSize = queue.size();

        /*
        peek(): Retrieves, but does not remove, the head of this queue.
        poll(): Retrieves and removes the head of this queue.

        -- Normally in a queue: Newest element is at the tail/insertion end
        -- What we want: Newest element should be at the head/removal end

         For the entire size of this queue:
         We add x:
         | insertion end/tail [x, 5, 4, 3, 2, 1] removal end/head |

         We look at the oldest element in the queue (which is in the head) and add it to the tail.
         | insertion end/tail [x, 5, 4, 3, 2, *1*] removal end/head |
         | insertion end/tail [*1*, x, 5, 4, 3, 2, *1*] removal end/head |

         Later we remove the oldest element from the head/removal end.
         | insertion end/tail [*1*, x, 5, 4, 3, 2] removal end/head |


         This ensures that the newest element is moved to the head of the queue (˶ᵔ ᵕ ᵔ˶)
         */

        // O(n)
        for (int i = 0; i < queueSize; i++) {

            queue.add(queue.peek());
            queue.poll();
        }
    }

    public Object pop() {

        if (queue.isEmpty()){
            System.out.println("Queue/stack is empty. Trying to pop --> Underflow!");
            throw new RuntimeException("Underflow");
        } else {
            return queue.poll();
        }

    }

    public Object top(){
        if (queue.isEmpty()){
            System.out.println("The stack is empty, nothing at the top!");
            throw new RuntimeException("Empty stack!");
        } else {
            return queue.peek();
        }
    }

    public int size() {
        return queue.size();
    }

}

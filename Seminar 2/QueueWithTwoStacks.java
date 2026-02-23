import java.util.Stack;

public class QueueWithTwoStacks {

    //s1 main, s2 temp
    private Stack<Object> stackOne = new Stack<>();
    private Stack<Object> stackTwo = new Stack<>();

    // O(n)
    public void enqueue(Object x) {

        /*
        First we move all the items in StackOne (1,2,3 -top-) into StackTwo (3,2,1 -top-) to make sure S1 is empty.
        Later we add the Object x into S1 (x), this ensures that the new item is added to the-
        -end(tail) of the "queue".
        After this, we pop everything in S2 (3,2,1-top-) and push them one by one into S1 -> (x,3,2,1 -top-).
        This ensures that x is at the end/tail..

        | 4 |   | 1 |
        | 3 |   | 2 |
        | 2 |   | 3 |
        |_1_|   |_4_|
         */

        while (!stackOne.isEmpty()){
            for(int i=0; i<= stackOne.size(); i++){
                Object item = stackOne.pop();
                stackTwo.push(item);
            }
            stackOne.push(x);
            for(int i = 0; i <= stackTwo.size(); i++){
                Object item = stackTwo.pop();
                stackOne.push(item);
            }

        }
    }

    // O(1)
    public void dequeue(){
        if (stackOne.isEmpty()){
            System.out.println("Queue (stackOne) is empty. Trying to remove items --> Underflow");
        } else {
            stackOne.pop();
        }

    }

    public Object front(){
        if (stackOne.isEmpty()){
            System.out.println("Queue (s1) is empty, nothing in the front!");
            throw new RuntimeException("Queue is empty");
        } else {
            return stackOne.peek();
        }
    }

    public int size(){
        return stackOne.size();
    }

}

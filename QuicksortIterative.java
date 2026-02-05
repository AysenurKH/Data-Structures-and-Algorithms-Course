import java.lang.reflect.Array;
import java.util.List;
import java.util.Random;
import java.util.Stack;

public class QuicksortIterative implements AlgorithmsInterface {

    @Override
    public String getName() {
        return "Quicksort Iterative";
    }

    @Override
    public List<Integer> run(List<Integer> listToBeSorted) {

        // Similar to recursive base case:
        if (listToBeSorted.size() <= 1) {
            return listToBeSorted;
        }

        Integer pivot;

        // will store arrays that consist of only 2 elements each: start and end that point to the listToBeSorted
        Stack<int[]> stack = new Stack<>();
        int[] integerArray = {0, listToBeSorted.size() - 1};
        stack.push(integerArray);

        //System.out.println("unsorted list: " + listToBeSorted);

        // as long as there is work to do AKA sublist indexes stored in stack
        while (!stack.isEmpty()) {
            int[] rangeToSort = stack.pop();
            int start = rangeToSort[0];
            //System.out.println("start of the range is: " + start);
            int end = rangeToSort[1];
            //System.out.println("end of the range is: " + end);

            // skipping the cases in which there are 1 or 0 elements in the listToBeSorted
            if (start >= end) {
                continue;
            }

            // left and right are indices, they scan the listToBeSorted from their relative directions
            // they check for possible "wrong place" elements
            // it is the "unchecked zone" : [left...........right]
            int left = start;
            int right = end;


            // --- choosing the pivot ---

            // -----> Last item on the list as pivot:
            pivot = listToBeSorted.get(end);


            // -----> Random pivot:
/*
                // we add +1 to make sure the last item is also included (amount of indices in the range):
                // +start because we want  to count from index start, not 0:

                Random random = new Random();
                int pivotIndex = start + random.nextInt(end - start + 1);
                pivot = listToBeSorted.get(pivotIndex);
*/


            // -----> Median of three as pivot:
/*
                    Integer firstElement = listToBeSorted.get(start);
                    Integer lastElement = listToBeSorted.get(end);
                    Integer middleElement = listToBeSorted.get((start+end)/2);

                    if ((firstElement <= middleElement && middleElement <= lastElement) || (lastElement <= middleElement && middleElement <= firstElement)) {
                        pivot = middleElement;
                    } else if ((middleElement <= firstElement && firstElement <= lastElement) || (lastElement <= firstElement && firstElement <= middleElement)) {
                        pivot = firstElement;
                    } else {
                        pivot = lastElement;
                    }
*/

            // --- continuation, common part ---

            // checks the indexes left and right to see fi there is unexamined parts of the range is left

            while (left <= right) {

                // look at the value at INDEX left if it is less than pivot, it is in correct place, decrement left to check the next spot
                while (listToBeSorted.get(left) < pivot) {
                    left++;
                }
                // look at the value at INDEX right if it is bigger than pivot, it is in correct place, increment right to check the next spot
                while (listToBeSorted.get(right) > pivot){
                    right --;
                }

                // check if the two pointers have crossed each other, when pointers cross each other there are no more elements left to check on the listToBeSorted
                // partitioning will be complete when left > right, so we will stop
                if (left <= right) {
                    // we swap the values that are in the pointers left and right, bc they are on the wrong side of the pivot
                    // shrink search space with increment, decrement
                    Integer temporary = listToBeSorted.get(left);
                    listToBeSorted.set(left, listToBeSorted.get(right));
                    listToBeSorted.set(right, temporary);
                    left ++;
                    right --;
                }
            }

            // this part is the replacement for recursion
            // we push new ranges from the listToBeSorted list only if they need sorting AKA has 2+ elements
            if (start < right) {
                stack.push(new int[] {start,right});
            }
            if (left < end) {
                stack.push(new int[] {left, end});
            }
        }
        System.out.println("sorted list: " + listToBeSorted);
    return listToBeSorted;}
}
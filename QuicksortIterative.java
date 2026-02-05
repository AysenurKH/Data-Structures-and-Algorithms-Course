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

        if (listToBeSorted.size() <= 1) {
            return listToBeSorted;
        }

        Integer pivot;

        // will store arrays that consist of only 2 elements each: start and end which point to the listToBeSorted
        Stack<int[]> stack = new Stack<>();
        int[] integerArray = {0, listToBeSorted.size() - 1};
        stack.push(integerArray);

        //System.out.println("unsorted list: " + listToBeSorted);


        while (!stack.isEmpty()) {
            int[] rangeToSort = stack.pop();
            int start = rangeToSort[0];
            //System.out.println("start of the range is: " + start);
            int end = rangeToSort[1];
            //System.out.println("end of the range is: " + end);


            if (start >= end) {
                continue;
            }

            // left[_______]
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

            while (left <= right) {
                while (listToBeSorted.get(left) < pivot) {
                    left++;
                }
                while (listToBeSorted.get(right) > pivot){
                    right --;
                }

                if (left <= right) {
                    Integer temporary = listToBeSorted.get(left);
                    listToBeSorted.set(left, listToBeSorted.get(right));
                    listToBeSorted.set(right, temporary);
                    left ++;
                    right --;
                }
            }

            if (start < right) {
                stack.push(new int[] {start,right});
            }
            if (left < end) {
                stack.push(new int[] {left, end});
            }
        }
        System.out.println(listToBeSorted);
    return listToBeSorted;}
}
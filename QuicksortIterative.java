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

        System.out.println("unsorted list: " + listToBeSorted);

        stack.push(integerArray);

        while (!stack.isEmpty()) {
            int[] rangeToSort = stack.pop();
            int start = rangeToSort[0];
            System.out.println("start of the range is: " +start);
            int end = rangeToSort[1];
            System.out.println("end of the range is: " +end);

            // Checking if the range (the sublist) has at least 2 element, therefore if it needs sorting
            // s == e : 1 element, sorted already
            // s > e : 0 elements, nothing to sort
            // s < e : possible elements
            if (start < end) {

                // --- choosing the pivot ---

                // -----> Last item on the list as pivot:
                pivot = listToBeSorted.get(end);


                // -----> Random pivot:
                /*
                Random random = new Random();
                // we add +1 to make sure the last item is also included (amount of indices in the range):
                // +start because we want  to count from index start, not 0:
                int pivotsIndex = start + random.nextInt(end - start + 1);

                // moving the pivot at the end of the list for easier partititoning:
                int temp = listToBeSorted.get(pivotsIndex);
                listToBeSorted.set(pivotsIndex, listToBeSorted.get(end));
                listToBeSorted.set(end, temp);
                pivot = listToBeSorted.get(end);
                */


                // -----> Median of three as pivot:
               /*
                    Integer firstIndex = start;
                    Integer lastIndex = end;
                    Integer middleIndex = (start + end) / 2;

                    Integer firstElement = listToBeSorted.get(firstIndex);
                    Integer lastElement = listToBeSorted.get(lastIndex);
                    Integer middleElement = listToBeSorted.get(middleIndex);

                    int medianIndex;

                    if ((firstElement <= middleElement && middleElement <= lastElement) || (lastElement <= middleElement && middleElement <= firstElement)) {
                        medianIndex = middleIndex;
                    } else if ((middleElement <= firstElement && firstElement <= lastElement) || (lastElement <= firstElement && firstElement <= middleElement)) {
                        medianIndex = firstIndex;
                    } else {
                        medianIndex = lastIndex;
                    }
                    // moving the pivot to the end of the list again for better partitioning:
                    int temp = listToBeSorted.get(medianIndex);
                    listToBeSorted.set(medianIndex, listToBeSorted.get(end));
                    listToBeSorted.set(end, temp);

                    pivot = listToBeSorted.get(end);
                */


                // --- continuation, common part ---

                // now partitioning:
                // just like in that youtube video, i tracks the enf of "<= pivot"
                // j is for scanning the list
                int i = start - 1;
                for (int j = start; j < end; j++) {
                    if (listToBeSorted.get(j) <= pivot) {
                        i++;

                        int temporary = listToBeSorted.get(i);
                        listToBeSorted.set(i, listToBeSorted.get(j));
                        listToBeSorted.set(j, temporary);
                    }
                }

                int temporary = listToBeSorted.get(i + 1);
                // moving the pivot element from the end to its final sorted location:
                listToBeSorted.set(i + 1, listToBeSorted.get(end));
                listToBeSorted.set(end, temporary);

                // the final, correct position of the pivot:
                int pivotIndex = i + 1;

                // the list now looks like: [start ... pivotIndex-1]  pivot  [pivotIndex+1 ... end]
                // now we will check the nr of elements in these new ranges just like start < end
                if (start < pivotIndex - 1) {
                    stack.push(new int[]{start, pivotIndex - 1});
                }

                if (pivotIndex + 1 < end) {
                    stack.push(new int[]{pivotIndex + 1, end});
                }
            }

        }
        System.out.println("sorted list: " + listToBeSorted);
        return listToBeSorted;
    }
}

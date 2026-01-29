import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Integer> myList = new ArrayList<>();
        myList.add(15);
        myList.add(19);
        myList.add(8);
        myList.add(4);
        myList.add(7);
        myList.add(87);
        myList.add(1);
        myList.add(31);
        myList.add(21);


        long startTime = System.nanoTime();
        System.out.println(quickSortRecursive(myList));
        long endTime = System.nanoTime();
        long duration = endTime - startTime;

        System.out.println("It took %d nanosec to sort with recursive quicksort algorithm".formatted(duration));

    }


    public static List<Integer> quickSortRecursive(List<Integer> listToBeSorted) {

        if (listToBeSorted.size() <= 1) {
            return listToBeSorted;
        }

        Integer pivot;

        List<Integer> smallerThanPivot = new ArrayList<>();
        List<Integer> sameAsPivot = new ArrayList<>();
        List<Integer> largerThanPivot = new ArrayList<>();

        // -----> Last item on the list as pivot:
        // pivot = listToBeSorted.get(listToBeSorted.size() -1);

        // -----> Random pivot:
        // Random random = new Random();
        // pivot = listToBeSorted.get(random.nextInt(listToBeSorted.size()));


        // -----> Median of three as pivot:
        Integer firstElement = listToBeSorted.get(0);
        Integer lastElement = listToBeSorted.get(listToBeSorted.size() - 1);
        Integer middleElement = listToBeSorted.get(listToBeSorted.size() / 2);

        List<Integer> threeToFindMedian = new ArrayList<>();
        threeToFindMedian.add(firstElement);
        threeToFindMedian.add(lastElement);
        threeToFindMedian.add(middleElement);

        Collections.sort(threeToFindMedian);
        System.out.println("The three items to find the median are here as sorted: " + threeToFindMedian);
        pivot = threeToFindMedian.get(1);

        System.out.println("pivot is: " + pivot);

        for (Integer element : listToBeSorted) {
            if (element < pivot) {
                smallerThanPivot.add(element);
            } else if (element > pivot) {
                largerThanPivot.add(element);
            } else sameAsPivot.add(element);
        }


        List<Integer> quicksortRecursivelySortedList = new ArrayList<>();
        quicksortRecursivelySortedList.addAll(quickSortRecursive(smallerThanPivot));
        quicksortRecursivelySortedList.addAll(sameAsPivot);
        quicksortRecursivelySortedList.addAll(quickSortRecursive(largerThanPivot));

        return quicksortRecursivelySortedList;


    }
}

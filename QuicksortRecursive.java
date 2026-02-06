import java.util.ArrayList;
import java.util.List;

public class QuicksortRecursive implements AlgorithmsInterface {

    @Override
    public String getName() {
        return "Quicksort Recursive";
    }

    @Override
    public  List<Integer> run(List<Integer> listToBeSorted){

        //Base case:
        if (listToBeSorted.size() <= 1) {
            return listToBeSorted;
        }

        Integer pivot;

        List<Integer> smallerThanPivot = new ArrayList<>();
        List<Integer> sameAsPivot = new ArrayList<>();
        List<Integer> largerThanPivot = new ArrayList<>();



        // -----> Last item on the list as pivot:
        pivot = listToBeSorted.get(listToBeSorted.size() -1);



        // -----> Random pivot:
        // Random random = new Random();
        // pivot = listToBeSorted.get(random.nextInt(listToBeSorted.size()));




        // -----> Median of three as pivot:
        /*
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
*/


        for (Integer element : listToBeSorted) {
            if (element < pivot) {
                smallerThanPivot.add(element);
            } else if (element > pivot) {
                largerThanPivot.add(element);
            } else sameAsPivot.add(element);
        }

        List<Integer> quicksortRecursivelySortedList = new ArrayList<>();


        quicksortRecursivelySortedList.addAll(run(smallerThanPivot));
        quicksortRecursivelySortedList.addAll(sameAsPivot);
        quicksortRecursivelySortedList.addAll(run(largerThanPivot));

        System.out.println("sorted list: " + quicksortRecursivelySortedList);
        return quicksortRecursivelySortedList;
    }

}

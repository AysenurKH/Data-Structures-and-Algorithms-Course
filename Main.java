import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.ArrayList;
import java.util.List;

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



        System.out.print(quickSortRecursive(myList));


    }


    public static List<Integer> quickSortRecursive(List<Integer> listToBeSorted) {

        if (listToBeSorted.size() <= 1) {
            return listToBeSorted;
        }


        List<Integer> smallerThanPivot = new ArrayList<>();
        List<Integer> sameAsPivot = new ArrayList<>();
        List<Integer> largerThanPivot = new ArrayList<>();


        Integer pivot = listToBeSorted.get(listToBeSorted.size() -1);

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


import java.util.List;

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

        // -----> Last item on the list as pivot:
        //pivot = listToBeSorted.get(listToBeSorted.size() - 1);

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
        */
        return null;
    }
}

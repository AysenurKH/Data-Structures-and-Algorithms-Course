import java.util.List;

public class InsertionSortRecursive implements AlgorithmsInterface {

    @Override
    public String getName() {
        return "Insertion Sort Recursive";
    }

    @Override
    public List<Integer> run(List<Integer> listToBeSorted) {

        //Base case:
        if (listToBeSorted.size() <= 1){
            return listToBeSorted;
        }

        System.out.println("\n\nBEGINNING");
        System.out.println("Unsorted list:" + listToBeSorted);
        Integer lastElement = listToBeSorted.removeLast();
        System.out.println("last element is : " + lastElement);
        System.out.println("removed :" +lastElement);


        run(listToBeSorted);

        int i = listToBeSorted.size() - 1;
        while (i >= 0 && listToBeSorted.get(i) > lastElement) {
            i--;
        }

        listToBeSorted.add(i+1, lastElement);
        System.out.println("adding %s to the index %d".formatted(lastElement, i+1));
        System.out.println("Sorted list " + listToBeSorted);
        return listToBeSorted;


        /*
        System.out.println("unsorted list: " +listToBeSorted);
        int lastElement = listToBeSorted.getLast();
        System.out.println("Last element on the list is %d".formatted(lastElement));
        int j = lastElement - 1;
        System.out.println("j value is %d".formatted(j));

        while (j > 0 && listToBeSorted.get(j) > lastElement){
            listToBeSorted.set(j+1, listToBeSorted.get(j));
            j--;
            System.out.println("j is now %d".formatted(j));
        }

        System.out.println("j+1 is %d".formatted(j+1));
        listToBeSorted.set(j+1, lastElement);
        System.out.println("new j+1 is %d".formatted(j+1));

        System.out.println("sorted list:" + listToBeSorted);


         */
    }

}

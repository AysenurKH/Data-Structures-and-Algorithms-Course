import java.util.List;

public class InsertionSortRecursive implements AlgorithmsInterface {

    @Override
    public String getName() {
        return "Insertion Sort Recursive";
    }

    @Override
    public List<Integer> run(List<Integer> listToBeSorted) {

        //Base case:
        if (listToBeSorted.size() <= 1) {
            return listToBeSorted;
        }

        //System.out.println("\n\nBEGINNING");
        //System.out.println("Unsorted list:" + listToBeSorted);
        Integer lastElement = listToBeSorted.remove(listToBeSorted.size() - 1);
        //System.out.println("last element is : " + lastElement);
        //System.out.println("removed :" +lastElement);


        listToBeSorted = run(listToBeSorted);

        int i = listToBeSorted.size() - 1;
        while (i >= 0 && listToBeSorted.get(i) > lastElement) {
            i--;
        }

        listToBeSorted.add(i + 1, lastElement);
        return listToBeSorted;
    }

}

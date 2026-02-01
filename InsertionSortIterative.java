import java.util.ArrayList;
import java.util.List;

public class InsertionSortIterative implements AlgorithmsInterface {

    @Override
    public String getName() {
        return "Insertion Sort Iterative.";
    }


    @Override
    public List<Integer> run(List<Integer> listToBeSorted) {

        System.out.println("unsorted list:" + listToBeSorted);

        List<Integer> temp = new ArrayList<>();

        for(int i = 1; i < listToBeSorted.size(); i++) {
            int keyElement = listToBeSorted.get(i);

            //System.out.println("Key element is %s".formatted(keyElement));

            int j = i - 1;
            //System.out.println("i is %d".formatted(i));
            //System.out.println("j is %d".formatted(j));

            while (j >= 0 && listToBeSorted.get(j) > keyElement) {
                listToBeSorted.set(j+1, listToBeSorted.get(j));
                j = j - 1;
            }
            listToBeSorted.set(j+1, keyElement);
            //System.out.println(listToBeSorted);
        }
        System.out.println("sorted list: " + listToBeSorted);
        return listToBeSorted;
    }




}

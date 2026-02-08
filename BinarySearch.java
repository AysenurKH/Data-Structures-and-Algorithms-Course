import java.util.List;

public class BinarySearch {


    public static boolean binarySearchMethod(Integer element, List<Integer> listToBeSearched) {


        //base case:
        if (listToBeSearched.isEmpty()) {
            return false;
        }

        int indexOfTheMiddleElementInTheList = listToBeSearched.size() / 2;
        Integer middleElement = listToBeSearched.get(indexOfTheMiddleElementInTheList);

/*
        System.out.println("List to be searched: " + listToBeSearched);
        System.out.println("Looking for the number: " + element);

        System.out.println("-------------------------");
*/
        // base case for the other possiblity:
        if (middleElement == element) {
            return true;
        }

        //[0..........mid ......... last]
        // checking the left half of the list: we only check from [0.......mid]
        if (middleElement > element) {
            //.subList(x, y) -> check the list from index x to index y. Including x, excluding y. Smaller version.
            return binarySearchMethod(element, listToBeSearched.subList(0, indexOfTheMiddleElementInTheList));
        } else {
            //checking the right half of the list: mid [mid+1 ........ last]
            return binarySearchMethod(element, listToBeSearched.subList(indexOfTheMiddleElementInTheList + 1, listToBeSearched.size()));
        }

    }
}



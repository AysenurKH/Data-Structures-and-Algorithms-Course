import java.util.List;

public class BinarySearch {


    public static boolean binarySearchMethod(Integer element, List<Integer> listToBeSearched){

    // compareTo() compares the current obj with the obj sent as a parameter
        int low = 0;
        int high = listToBeSearched.size() - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            // could this be my base case?
            if(listToBeSearched.get(mid) == element) {
                return true;
            }

            if (listToBeSearched.get(mid) > element) {
                high = mid;
                mid = mid / 2;
                binarySearchMethod(element, listToBeSearched);
            }

            if (listToBeSearched.get(mid) < element) {
                low = mid;
                mid = (low + high) / 2;
                binarySearchMethod(element, listToBeSearched);
            }
        }
    return false;
    }
}

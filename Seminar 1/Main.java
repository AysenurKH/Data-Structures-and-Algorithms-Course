import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        long startTime;
        long endTime;


        System.out.println("Select a sorting algorithm type: \n A) Quicksort Recursive \n B) Quicksort Iterative \n C) Insertion Sort Recursive \n D) Insertion Sort Iterative");
        String algoType = scanner.nextLine();


        AlgorithmsInterface algorithm = null;
        if (algoType.equalsIgnoreCase("A")) {
            algorithm = new QuicksortRecursive();
        } else if (algoType.equalsIgnoreCase("B")) {
            algorithm = new QuicksortIterative();
        } else if (algoType.equalsIgnoreCase("C")) {
            algorithm = new InsertionSortRecursive();
        } else if (algoType.equalsIgnoreCase("D")) {
            algorithm = new InsertionSortIterative();
        } else System.out.println("Enter valid response.");


        System.out.println("Select input size: \n A) 100 \n B) 1.000 \n C) 10.000 \n D) 100.000 \n E) 1.000.000 \n F)TESTING 5");
        String inputSizeSelection = scanner.nextLine();

        int inputSize = 0;

        if (inputSizeSelection.equalsIgnoreCase("A")) {
            inputSize = 100;
        } else if (inputSizeSelection.equalsIgnoreCase("B")) {
            inputSize = 1_000;
        } else if (inputSizeSelection.equalsIgnoreCase("C")) {
            inputSize = 10_000;
        } else if (inputSizeSelection.equalsIgnoreCase("D")) {
            inputSize = 100_000;
        } else if (inputSizeSelection.equalsIgnoreCase("E")) {
            inputSize = 1_000_000;
        } else if (inputSizeSelection.equalsIgnoreCase("F")) {
            inputSize = 5;

        }

        List<Integer> listToBeSorted = readFromTextFileAndCreateTheListToBeSorted(inputSize);
        //System.out.println("Unsorted list: " + listToBeSorted);
        List<Integer> sortedList = new ArrayList<>();

        startTime = System.nanoTime();
        sortedList = algorithm.run(listToBeSorted);
        endTime = System.nanoTime();
        System.out.println(sortedList);
        System.out.println("Total time for inputSize %d and algorithm %s is:".formatted(inputSize, algorithm.getName()));
        System.out.println(endTime - startTime + " nanoseconds.");

        System.out.println("Do you want to do a binary search on the sorted list? Y/N");
        String searchOrNot = scanner.nextLine();
        if (searchOrNot.equalsIgnoreCase("Y")) {
            System.out.println("Enter the number you would like to search for: ");
            String userInput = scanner.nextLine();
            int numberToBeSearched = Integer.parseInt(userInput);

            BinarySearch binarySearch = new BinarySearch();
            long startTimeBinarySearch = System.nanoTime();
            boolean resultOfTheSearch = binarySearch.binarySearchMethod(numberToBeSearched, sortedList);
            long endTimeBinarySearch = System.nanoTime();
            if (resultOfTheSearch) {
                System.out.println("Number exists in the list");
                System.out.println("Total binary search time for input size %d and sorting algorithm %s is:".formatted(inputSize, algorithm.getName()));
                System.out.println(endTimeBinarySearch-startTimeBinarySearch);

            } else {
                System.out.println("Total binary search time for input size %d and sorting algorithm %s is:".formatted(inputSize, algorithm.getName()));
                System.out.println(endTimeBinarySearch-startTimeBinarySearch);
                System.out.println("Number does NOT exist in the list");
            }


        }
    }

    // ---------- Helper Methods ----------

    public static List<Integer> readFromTextFileAndCreateTheListToBeSorted(int inputSize) {

        List<Integer> listToBeSorted = new ArrayList<>();
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("Seminar 1 - File with random numbers.txt"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        try {
            String line;
            for (int i = 0; i < inputSize; i++) {
                line = bufferedReader.readLine();
                listToBeSorted.add(Integer.valueOf(line));
            }
        } catch (IOException e) {
            System.out.println("IO exception occurred.");
        }
        return listToBeSorted;
    }
}


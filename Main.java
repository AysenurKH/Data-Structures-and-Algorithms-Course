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
        long duration;


        System.out.println("Select algorithm type: \n A) Quicksort Recursive \n B) Quicksort Iterative \n C) Insertion Sort Recursive \n D) Insertion Sort Iterative: ");
        String algoType = scanner.nextLine();


        AlgorithmsInterface algorithm = null;
        if(algoType.equalsIgnoreCase("A")){
             algorithm = new QuicksortRecursive();
        } else if(algoType.equalsIgnoreCase("B")){
            algorithm = new QuicksortIterative();
        } else if (algoType.equalsIgnoreCase("C")) {
            algorithm = new InsertionSortRecursive();
        } else if (algoType.equalsIgnoreCase("D")) {
            algorithm = new InsertionSortIterative();
        } else System.out.println("Enter valid response.");




        System.out.println("Select input size: \n A) 100 \n B) 1.000 \n C) 10.000 \n D) 100.000 \n E) 1.000.000");
        String inputSizeSelection = scanner.nextLine();

        int inputSize = 0;

        if(inputSizeSelection.equalsIgnoreCase("A")){
            inputSize = 100;
        } else if(inputSizeSelection.equalsIgnoreCase("B")){
            inputSize = 1_000;
        } else if (inputSizeSelection.equalsIgnoreCase("C")) {
            inputSize = 10_000;
        } else if (inputSizeSelection.equalsIgnoreCase("D")) {
            inputSize = 100_000;
        } else if (inputSizeSelection.equalsIgnoreCase("E")) {
            inputSize = 1_000_000;
        }

        List<Integer> listToBeSorted = readFromTextFileAndCreateTheListToBeSorted(inputSize);

        startTime = System.nanoTime();
        algorithm.run(listToBeSorted);
        endTime = System.nanoTime();
        System.out.println("Total time for inputSize %d and algorithm %s".formatted(inputSize, algorithm.getName()));







        if (algoType.equalsIgnoreCase("A")) {
            System.out.println("Select input size: \n A) 100 \n B) 1.000 \n C) 10.000 \n D) 100.000 \n E) 1.000.000");
            String inputSelection = scanner.nextLine().toUpperCase();

            int inputSize = 0;
            switch (inputSelection) {
                case "A":
                    inputSize = 100;
                    break;

                case "B":
                    inputSize = 1_000;
                    break;

                case "C":
                    inputSize = 10_000;
                    break;

                case "D":
                    inputSize = 100_000;
                    break;

                case "E":
                    inputSize = 1_000_000;
                    break;
            }

            startTime = System.nanoTime();
            System.out.println("The sorted list: " + quickSortRecursive(readFromTextFileAndCreateTheListToBeSorted(inputSize)));
            endTime = System.nanoTime();
            duration = endTime - startTime;
            System.out.println("It took %d nanoseconds to run this algorithm".formatted(duration));

        } else if (algoType.equalsIgnoreCase("B")) {
            System.out.println("Select input size: \n A) 100 \n B) 1.000 \n C) 10.000 \n D) 100.000 \n E) 1.000.000");
            String inputSelection = scanner.nextLine().toUpperCase();

            switch (inputSelection) {
                case "A":

                    break;
                case "B":

                    break;
                case "C":

                case "D":

                case "E":

            }

        } else if (algoType.equalsIgnoreCase("C")) {

        } else if (algoType.equalsIgnoreCase("D")) {

        } else System.out.println("Enter a valid option.");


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
            for (int i = 0; i <= inputSize; i++) {
                line = bufferedReader.readLine();
                listToBeSorted.add(Integer.valueOf(line));
            }
        } catch (IOException e) {
            System.out.println("IO exception occurred.");
        }
        return listToBeSorted;
    }

}

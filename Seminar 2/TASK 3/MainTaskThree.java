import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class MainTaskThree {
    public static void main(String[] args) {

         /*
    N : number of people
    M : number of passes among people. After M passes, the person holding the potato is eliminated.

    -.-The circle closes ranks-.-
    Person who was sitting after the eliminated picks up the potato.

     */
        //logarithmically increasing input sizes:
        final int smallPeopleSize = 100;
        final int mediumPeopleSize = 1_000;
        final int largePeopleSize = 10_000;

        final int numberOfPasses = 7;

        long timeBeforeRunning = System.currentTimeMillis();
        long timeAfterRunning = System.currentTimeMillis();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Select a solution implementation to Josephus' problem: \n A) ArrayList solution \n B) ArrayList + Iterator solution \n C) Custom LinkedList solution \n D) LinkedList + Iterator solution");
        String solution = scanner.nextLine();


        if (solution.equalsIgnoreCase("A")) {

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusArrayList(100, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 100 and ArrayList solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusArrayList(1000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 1.000 and ArrayList solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusArrayList(10000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 10.000 and ArrayList solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusArrayList(100000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 100.000 and ArrayList solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

        } else if (solution.equalsIgnoreCase("B")) {

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusArrayListIterator(100, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 100 and ArrayList + Iterator solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusArrayListIterator(1000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 1.000 and ArrayList + Iterator solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusArrayListIterator(10000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 10.000 and ArrayList + Iterator solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusArrayListIterator(100000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 100.000 and ArrayList + Iterator solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

        } else if (solution.equalsIgnoreCase("C")) {

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusMyLinkedList(100, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 100 and Custom LinkedList solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusMyLinkedList(1000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 1.000 and Custom LinkedList solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusMyLinkedList(10000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 10.000 and Custom LinkedList solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusMyLinkedList(100000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 100.000 and Custom LinkedList solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

        } else if (solution.equalsIgnoreCase("D")) {

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusLinkedListIterator(100, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 100 and LinkedList + Iterator solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusLinkedListIterator(1000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 1.000 and LinkedList + Iterator solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusLinkedListIterator(10000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 10.000 and LinkedList + Iterator solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

            timeBeforeRunning = System.currentTimeMillis();
            Josephus.josephusLinkedListIterator(100000, numberOfPasses);
            timeAfterRunning = System.currentTimeMillis();
            System.out.println("Total runtime for inputSize 100.000 and LinkedList + Iterator solution is:");
            System.out.println(timeAfterRunning - timeBeforeRunning);
            System.out.println("\n");

        }

    }

}

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainTaskOne {


    public static void main(String[] args) {

        int[] input = {10, 12, 1, 14, 6, 5, 8, 15, 3, 9, 7, 4, 11, 13, 2};

        /*
        ALGORITHM 1:
         */
        System.out.println("Algorithm One: inserting one at a time");
        BinaryMinHeap myHeap = new BinaryMinHeap(20);

        //for each item in input, add it to the heap
        for (int value : input) {
            myHeap.insert(value);
        }
        myHeap.printHeapArray();


        /*
        ALGORITHM 2:
         */
        System.out.println("Algorithm Two: building heap by adding randomly");
        BinaryMinHeap mySecondHeap = new BinaryMinHeap(input.length);
        mySecondHeap.buildHeap(input);
        mySecondHeap.printHeapArray();


        /*
        TRAVERSALS Task 1-c
         */

        //ALGORITHM 1
        System.out.println("\nTraversals for Algorithm 1 Heap:");

        System.out.print("Preorder: ");
        myHeap.preOrder(0);
        System.out.println();

        System.out.print("Inorder: ");
        myHeap.inOrder(0);
        System.out.println();

        System.out.print("Postorder: ");
        myHeap.postOrder(0);
        System.out.println();

        System.out.print("Level order: ");
        myHeap.levelOrder();
        System.out.println();


        //ALGORITHM 2

        /*
    ALGORITHM 2
     */
        System.out.println("\nAlgorithm Two: building heap by adding randomly");

        mySecondHeap.buildHeap(input);
        mySecondHeap.printHeapArray();

        System.out.println("\nTraversals for Algorithm 2 Heap:");

        System.out.print("Preorder: ");
        mySecondHeap.preOrder(0);
        System.out.println();

        System.out.print("Inorder: ");
        mySecondHeap.inOrder(0);
        System.out.println();

        System.out.print("Postorder: ");
        mySecondHeap.postOrder(0);
        System.out.println();

        System.out.print("Level order: ");
        mySecondHeap.levelOrder();
        System.out.println();

    /*
    TASK 1-d
     */


        int[] sizes = {100, 1_000, 10_000, 100_000, 1_000_000};

//        System.out.println("Size\tAlgorithm1_Insert\tAlgorithm2_BuildHeap");

        for (int size : sizes) {
            int[] data = readFromFile(size);

            //O(nlogn)
            long runtimeAlg1 = BinaryMinHeap.measureAlgorithm1(data);
            System.out.println("Algorithm 1 Insert. Input Size: "+ size + " Runtime: " +runtimeAlg1);

        }

        for (int size : sizes) {
            int[] data = readFromFile(size);

            //O(n)
            long runtimeAlg2 = BinaryMinHeap.measureAlgorithm2(data);
            System.out.println("Algorithm 2 Hbuild. Input Size: "+ size + " Runtime: " +runtimeAlg2);//            System.out.println(size + "\t" + runtimeAlg1 + "\t\t" + runtimeAlg2);

        }
        /*
                | Input Size | Algorithm 1 (Insert) | Algorithm 2 (BuildHeap) |
                | ---------- | -------------------- | ----------------------- |
                | 100        | 54000                | 65700                   |
                | 1000       | 227300               | 375000                  |
                | 10000      | 1133300              | 284400                  |
                | 100000     | 5155100              | 3557700                 |
                | 1000000    | 19172400             | 12626000                |

          For Algorithm1 : each insert costs O(logn) -> whole algo is O(n.logn)
          For Algorithm2: heapifying down builds the tree one node at a time -> O(n) which is slower
        */


    }

    /*
    TASK 1-d
     */

    public static int[] readFromFile(int inputSize) {

        List<Integer> listToBeSorted = new ArrayList<>();
        BufferedReader bufferedReader = null;

        int[] numbersArray = new int[inputSize];

        try {
            bufferedReader = new BufferedReader(new FileReader("Seminar 1 - File with random numbers.txt"));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        try {
            String line;
            for (int i = 0; i < inputSize; i++) {
                line = bufferedReader.readLine();
                // trim() to remove whitespace
                numbersArray[i] = Integer.parseInt(line.trim());
            }
        } catch (IOException e) {
            System.out.println("IO exception occurred.");
        }
        return numbersArray;
    }


}


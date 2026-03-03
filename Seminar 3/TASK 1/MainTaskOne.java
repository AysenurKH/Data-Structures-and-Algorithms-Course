public class MainTaskOne {
    public static void main(String[] args) {

        int[] input = {10, 12, 1, 14, 6, 5, 8, 15, 3, 9, 7, 4, 11, 13, 2};

        /*
        ALGORITHM 1:
         */
        System.out.println("Algorithm One: inserting one at a time");
        BinaryMinHeap myHeap = new BinaryMinHeap(20);

        //for each item in input, add it to the heap
        for ( int value : input) {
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


    }
}

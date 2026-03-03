import java.util.ArrayList;

public class BinaryHeap {

    /*
    Tree structures in Arrays are called heaps.
    Array represented as ---> Tree = Heap

    Heaps start at index 1.

    with parent i:
        - left child = 2i
        - right child = 2i +1

    with child j:
        - parent = j/2 (int division)



    Minimum Heap = The one with the smallest value has the highest priority.
    value of parent < value of children
    insert O(logn)
    deleteMin O(logn)

    Heapify up used after insertion. New node is added to the end and swapped with its parent iteratively until the head node is restored.
    Heapify down used after removing the root. the last node replaces the root then swapped with its smallest child iteratively.
     */

    private Integer[] array;

    public Integer[] getArray() {
        return array;
    }

    public void insert(int item, Integer[] heap, int size){

        boolean done = false;
        int position = size +1; //position to insert

        while(! done) {
            int parent = position / 2;
            if (heap[parent] < heap [position]){
                heap[position] = item; //inserted
                done = true;
            } else { //climbing the tree up
                heap[position] = heap[parent];
                position = parent;
            }
        }
    }



}

public class BinaryMinHeap {

    /*
    Tree structures in Arrays are called heaps.
    Array represented as ---> Tree = Heap

    In the lecture we learned:
    Heaps start at index 1.

    with parent i:
        - left child = 2i +1
        - right child = 2i
    with child j:
        - parent = j/2 (int division)

    BUT Java arrays start at index 0, so to make things easier we will use:

    heaps start at index 0.

    with parent i:
        - left child = 2i + 1
        - right child = 2i + 2
    with child j:
        - parent = (j-1) / 2



    Minimum Heap = The one with the smallest value has the highest priority.
    value of parent < value of children
    insert O(logn)
    deleteMin O(logn)

    Heapify up used after insertion. New node is added to the end and swapped with its parent iteratively until the head node is restored.
    Heapify down used after removing the root. the last node replaces the root then swapped with its smallest child iteratively.
     */

    private int[] heapArray;
    private int size;

    public BinaryMinHeap(int capacityOfHeapArray) {
        heapArray = new int[capacityOfHeapArray];
        size = 0;
    }

    public int parentNode(int child){
        return (child-1)/2;
    }

    public int rightChildNode(int parent){
        return 2*parent +2;
    }

    public int leftChildNode (int parent){
        return 2*parent +1;
    }

    // Swaps the position of two nodes in the heap.
    public void swapping(int a, int b){
        int temporary = heapArray[a];
        heapArray[a] = heapArray[b];
        heapArray[b] = temporary;
    }



    /*
    Algorithm 1 - task a
     */


    /*
    Starting from the newly inserted node we compare it to the parent.
    If the child < parent; we swap them.
    We heapify up AKA climb up the tree adn repeat the process.


    heapifyUp() has O(logn) time complexity because it moves elements 1 level up. it is a binary tree structure.
    start from the index and climb up the tree until the tree is restored as minheap
    */
    public void heapifyUp(int index){

        while(index > 0 && heapArray[index] < heapArray[parentNode(index)]) {
            swapping(index, parentNode(index));
            index = parentNode(index);
        }
    }

    // has O(logn) time complexity as well bc it calls heapifyUp(), the others are constant time.
    public void insert(int value){
        // add value to the heapArray
        heapArray[size] = value;
        //start from the newly added element and climb up the tree until the tree is restored as minheap
        heapifyUp(size);
        size++;
    }




    // restoring minheap properties by moving a node down in the tree
    // O(logn) -> moves elements one level down just like heapifyUp
    public void heapifyDown(int index){

        /* continue while the node has at least one left child bc in a complete binary tree
        if left child exists then node is not a leaf; if left child does not exist then it is a leaf so we stop
        */
        while (leftChildNode(index) < size) {

            // we just assume left is the smaller one
            int smallerChild = leftChildNode(index);

            // then checking to sww ehich child is smaller
            if (rightChildNode(index) < size && heapArray[rightChildNode(index)] < heapArray[leftChildNode(index)]) {
                smallerChild = rightChildNode(index);
            }

            //we break out of the loop if the current node is smaller than both children else we swap the smallest child wit the current node
            if (heapArray[index] <= heapArray[smallerChild]) {
                break;
            }

            swapping(index, smallerChild);
            index = smallerChild;
        }


    }

    // time complexity: O(logn)
    public int deleteMin() {
        //O(1)
        if (size == 0){
            throw new RuntimeException();
        }

        // root node has the minimum value in minheap
        int min = heapArray[0];
        heapArray[0] = heapArray[size-1];
        size--;

        //O(logn)
        heapifyDown(0);
        return min;
    }

    /*
    Algorithm 2 - task b
     */

    /*
    This is like the lecture slides building a heap algorithm 2.
    We randomly stash the elements into a heap.
    For all internal nodes (non leaf) we call heapifyDown to have hap order property
    It has O(n) time complexity
     */
    public void buildHeap(int[] array) {
        heapArray = array.clone();
        size = array.length;

        // (size/2 - 1) bc all nodes after this are leaves and leaves already have correct heap structure
        // tha last internal node is at (n/2)-1
        for (int i = size/2 - 1; i >= 0; i--) {
            //move the node down until the heap property is done
            heapifyDown(i);
        }
    }


    public void printHeapArray(){
        for(int i= 0; i < size; i++){
            System.out.println(heapArray[i] + " ");
        }
    }

    /*
    TASK 1-c
    Traversing through the heap.
    PRE-ORDER: node, left, right
    IN-ORDER: left, node, right
    POST-ORDER: left, right, node
    LEVEL-ORDER: visiting all nodes of a tree level by level, starting from root and moving left to right in each lvl.

    Each traversal method visits every node once so the time complx. for all of the four are O(n)
     */

    public void preOrder(int index) {
        if (index >= size) return;

        //Node, left, right
        System.out.print(heapArray[index] + " ");
        preOrder(leftChildNode(index));
        preOrder(rightChildNode(index));
    }


    public void inOrder(int index) {
        if (index >= size) return;

        // left, node, right
        inOrder(leftChildNode(index));
        System.out.print(heapArray[index] + " ");
        inOrder(rightChildNode(index));
    }

    public void postOrder(int index) {
        if (index >= size) return;

        //left, right, node
        postOrder(leftChildNode(index));
        postOrder(rightChildNode(index));
        System.out.print(heapArray[index] + " ");
    }

    public void levelOrder() {
        //from root, level by level, starting from left to right in each level
        for (int i = 0; i < size; i++) {
            System.out.print(heapArray[i] + " ");
        }
    }

    /*
    TASK 1-d
     */

    public static long measureAlgorithm1(int[] array) {

        BinaryMinHeap heap = new BinaryMinHeap(array.length);

        long start = System.nanoTime();
        for (int value : array) {
            heap.insert(value);
        }
        long end = System.nanoTime();

        return (end - start);
    }

    
    public static long measureAlgorithm2(int[] data) {

        BinaryMinHeap heap = new BinaryMinHeap(data.length);

        long start = System.nanoTime();
        heap.buildHeap(data);
        long end = System.nanoTime();

        return (end - start);
    }


    /*
    TASK 1-e

    both insert and deleteMin have the same time complexity of O(logn)

    insert calls heapifyUp which has O(logn) tm.cplx. otherwise everything else in it has constant time
    deleteMin calls heapifyDown which has O(logn) tm. cplx. and everything else in this method also has constant time

     */

}

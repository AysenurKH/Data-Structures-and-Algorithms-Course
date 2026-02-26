import java.util.ArrayList;

public class MyLinkedList {

    private MyNode headNode;


    // In the constructor we set them to null to create an empty linked list.
    public MyLinkedList() {
        headNode = null;

    }


    public void addNodeToTail(MyNode node) {

        if (headNode == null) {
            // Both head and tail nodes are the same thing in case of a single node.
            headNode = node;

        } else {
            MyNode currentNode = headNode;
            while (!(currentNode.getNextNodesAddress() == null)) {
                currentNode = currentNode.getNextNodesAddress();
            }
            currentNode.setNextNodesAddress(node);
        }

    }


    public MyNode getNodeByIndex(int index) {

        /*
            When we link nodes together with referencing, we don't store the next node inside the previous node:
            We store the memory location AKA address of the next node in the previous node.

            [ Node A | address of Node B ] → [ Node B | address of Node C ]
        */

        //We start the iteration at the beginning node:
        MyNode currentNode = headNode;
        if (index < 0 || headNode == null) {
            throw new IndexOutOfBoundsException();
        }

        for (int i = 0; i < index; i++) {
            //We check if the index we got is more than the amount of nodes in the LL. If at any point a node is null then it is past the last tail node.
            if (currentNode == null) {
                throw new IndexOutOfBoundsException();
            }
            currentNode = currentNode.getNextNodesAddress();
        }
        return currentNode;
    }


    public void removeNodeByIndex(int index) {

        if (index == 0) {
            headNode = headNode.getNextNodesAddress();
            return;
        }

        // Starting from the head node agan
        MyNode currentNode = headNode;

        /*
        index-1 so that we can stop at the node that comes before the one we wanna delete because we want to
        change its nextNodeAddress. We want it to point to the node that comes after the node that we want to delete.
         */
        for (int i = 0; i < index - 1; i++) {
            currentNode = currentNode.getNextNodesAddress();
        }

        //I wanna delete B but A is the last node in the LL -index out of pigeons
        if (currentNode.getNextNodesAddress() == null) {
            throw new IndexOutOfBoundsException();
        }
        // A -> B -> C If we delete B. We make sure A points to C.
        currentNode.setNextNodesAddress(currentNode.getNextNodesAddress().getNextNodesAddress());
    }

    public int size(){
        // A -> B -> C -> D
        MyNode current = headNode;

        int size = 0;

        while(!(current==null)){
            current= current.getNextNodesAddress(); //b c d null
            size++; //1 2 3 4
        }
        return size;
    }


    public void printLinkedList() {

        MyNode current = headNode;
        while (!(current == null)) {
            System.out.println(current.getName());
            current = current.getNextNodesAddress();
        }

    }
}

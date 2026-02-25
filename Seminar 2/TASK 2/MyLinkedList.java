public class MyLinkedList {

    private MyNode headNode;
    private MyNode tailNode;
    private int sizeOfLinkedList;

    // In the constructor we set them to null to create an empty linked list.
    public MyLinkedList() {
        headNode = null;
        tailNode = null;
        sizeOfLinkedList = 0;
    }


    public void setHeadNode(MyNode headNode) {
        this.headNode = headNode;
        sizeOfLinkedList ++;
    }


    public MyNode getHeadNode() {
        return headNode;
    }


    public void setTailNode(MyNode tailNode) {
        this.tailNode = tailNode;
        sizeOfLinkedList ++;
    }


    public MyNode getTailNode() {
        return tailNode;
    }


    public void addNodeToTail(MyNode node) {
        if (sizeOfLinkedList == 0) {
            // Both head and tail nodes are the same thing in case of a single node.
            headNode = node;
            tailNode = node;
        } else {
            // We link the old tailnode's pointer to the new node.
            tailNode.setNextNodesAddress(node);
            // Reset the tailnode as the most recent node.
            tailNode = node;
        }
        sizeOfLinkedList++;
    }


    public MyNode getNodeByIndex(int index) {
        if (index < 0 || index >= sizeOfLinkedList) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        /*
            When we link nodes together with referencing, we don't store the next node inside the previous node:
            We store the memory location AKA address of the next node in the previous node.

            [ Node A | address of Node B ] → [ Node B | address of Node C ]
        */

        //We start the iteration at the beginning node:
        MyNode currentNode = headNode;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.getNextNodesAddress();
        }
        return currentNode;
    }


    public void removeNodeByIndex(int index){
        if (index < 0 || index >= sizeOfLinkedList) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        if (index == 0) {
            headNode = null;
            return;
        }

        // Starting from the head node agan
        MyNode currentNode = headNode;

        /*
        index-1 so that we can stop at the node that comes before the one we wanna delete because we want to
        change its nextNodeAddress. We want it to point to the node that comes after the node that we want to delete.
         */
        for(int i= 0; i < index-1; i++){
            currentNode = currentNode.getNextNodesAddress();
        }

        // In the case where we stop at the node that comes right before the tail node. aka we want to delete the tailnode.
        if (currentNode.getNextNodesAddress() == tailNode) {
            tailNode = null;
        }

        MyNode temp;
        // A -> B -> C If we delete B. We make sure A points to C.
        currentNode.setNextNodesAddress(currentNode.getNextNodesAddress().getNextNodesAddress());
        sizeOfLinkedList --;
    }


    public void printLinkedList(){

        MyNode current = headNode;
        for(int i = 0; i < sizeOfLinkedList; i++){
            System.out.println(current.getName());
            current = current.getNextNodesAddress();
        }
    }


}

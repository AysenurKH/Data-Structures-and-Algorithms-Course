public class MainTaskTwo {

    public static void main(String[] args) {

        /*
        MyNode node0 = new MyNode("jellipad");
        MyNode node1 = new MyNode("telikan");
        MyNode node2 = new MyNode("beni");

        node0.nextNodesAddress = node1;
        System.out.println(node0);
        */
        //-------------------------------------------------------------//

        MyNode firstNode = new MyNode("A");
        MyNode secondNode = new MyNode("B");
        MyNode thirdNode = new MyNode("C");
        MyNode fourthNode = new MyNode("D");

        MyLinkedList myLinkedList = new MyLinkedList();
        myLinkedList.addNodeToTail(firstNode);
        myLinkedList.addNodeToTail(secondNode);
        myLinkedList.addNodeToTail(thirdNode);
        myLinkedList.addNodeToTail(fourthNode);

        myLinkedList.printLinkedList();
        System.out.println(myLinkedList.size());

        //System.out.println(myLinkedList.getTailNode().name);
    }

}
public class MyNode {

    public String name;
    public MyNode nextNode;


    public MyNode(String name, MyNode nextNode){
        this.name = name;
        this.nextNode = nextNode;
    }

    //Constructor for the end node.
    public MyNode (String name){
        this.name = name;
    }
}

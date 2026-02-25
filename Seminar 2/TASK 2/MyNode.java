public class MyNode {

    private String name;
    // A reference (address) variable. NOT another full node inside the class since we don't instantiate.
    private MyNode nextNodesAddress;

    /*
    When we link nodes together with referencing, we don't store the next node inside the previous node:
    We store the memory location AKA address of the next node in the previous node.

    [ Node A | address of Node B ] → [ Node B | address of Node C ]
     */


    public MyNode(String name, MyNode nextNodesAddress){
        this.name = name;
        this.nextNodesAddress = nextNodesAddress;
    }

    //Constructor for the end node.
    public MyNode (String name){
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setNextNodesAddress(MyNode nextNodesAddress) {
        this.nextNodesAddress = nextNodesAddress;
    }

    public MyNode getNextNodesAddress() {
        return nextNodesAddress;
    }

    //    @Override
//    public String toString(){
//        String nameField= "Current node name field: %s".formatted(name);
//        return nameField + "\n" ;
//    }
}

public class MainTaskTwo {

    public static void main(String[] args) {

        MyNode node0 = new MyNode("jellipad");
        MyNode node1 = new MyNode("telikan");
        MyNode node2 = new MyNode("beni");

        node0.nextNode = node1;
        System.out.println(node0);
    }
}
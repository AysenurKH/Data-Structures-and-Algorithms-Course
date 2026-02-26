import java.util.ArrayList;
import java.util.List;

public class Josephus {


    public int josephusArrayList(int numberOfPeople, int numberOfPasses){
        List<Integer> list = new ArrayList<>();

        // Populating the list for every person
        for(int i=0; i <= numberOfPeople; i++){
            list.add(i);
        }

        // starting position to loop through people in the list
        int index =0;

        /*
        We want to remove a person from the list until a sole survivor remains.

         */
        while(list.size() >1){
            /*
            We do numberOfPasses-1 because when we start counting the people on the list the first person on the list
            will be 1. So if we wanna remove the 3rd person we have to remember that we start counting at 1: aka
            we only have to move forward 3-1=2 times, therefore (numOfPasses-1).

            We add (numOfPasses-1) to the index bc index is the starting position. Think of moving forward on tiles.
            We are already on position index to begin with.

            We do modulo to wrap around : circle.
             */
            index = ((index + (numberOfPasses -1))) % list.size();
            list.remove(index);
        }

        Integer soleSurvivor = list.get(0);

    return soleSurvivor;}


    public int josephusMyLinkedList(int numberOfPeople, int numberOfPasses){
        MyLinkedList linkedList = new MyLinkedList();

        /*
        Creating nodes for each person and adding the nodes to my linked list.
         */
        for(int i=0; i <= numberOfPeople; i++){
            MyNode person = new MyNode("%d".formatted(i));
            linkedList.addNodeToTail(person);
        }

        int index = 0;

        while(linkedList.size()>1){
            index = ((index + numberOfPasses - 1)) % linkedList.size();
            linkedList.removeNodeByIndex(index);
        }

        MyNode soleSurvivor = linkedList.getNodeByIndex(0);
        /*
        node.getName() returns a Str. Here we convert that into Integer and return that as the survivor.
         */
        int result = Integer.parseInt(soleSurvivor.getName());

        return result;
    }


}

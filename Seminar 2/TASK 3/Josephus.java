import java.util.*;

public class Josephus {


    public static int josephusArrayList(int numberOfPeople, int numberOfPasses){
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


    public static int josephusMyLinkedList(int numberOfPeople, int numberOfPasses){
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


    public static int josephusArrayListIterator(int numberOfPeople, int numberOfPasses){

        List<Integer> list = new ArrayList<>();
        // fetching an iterator from the arraylist object which has access to the private iterator class, apparently.
        // think of it as a cursor that points. "Returns a list iterator over the elements in this list" doc.

        // populating the list same as before:
        for(int i=0; i <= numberOfPeople; i++){
            list.add(i);
        }

        ListIterator<Integer> iterator = list.listIterator();

        //while there are more than 1 people to check:
        while (list.size() >1){

            //moving forward in the list numberOfPasses time to land on the person to remove
            for(int i=0; i < numberOfPasses; i++){
                //checkin if there is a next element in the list where the iterator is pointing at
                // if not we "wrap around" the list aka start over.
                // iterator starts BEFORE the first element, when we call next() it goes to the firs element
                if (!iterator.hasNext()){
                    iterator = list.listIterator();
                }
                // "Returns the next element in the list and advances the cursor position." doc.
                iterator.next();
            }

            //"Removes from the list the last element that was returned by next() or previous()" doc.
            // removing the person we point at after int "numberOfPasses"
            iterator.remove();
            //in case of removing the last person in the list we wrap over to the start of the list
            if(!iterator.hasNext()){
                iterator = list.listIterator();
            }
        }
        Integer soleSurvivor = list.get(0);

        return soleSurvivor;
    }

    public static int josephusLinkedListIterator(int numberOfPeople, int numberOfPasses){
        LinkedList<Integer> linkedList = new LinkedList<>();

        // populating the list same as before:
        for(int i=0; i <= numberOfPeople; i++){
            linkedList.add(i);
        }

        ListIterator<Integer> iterator = linkedList.listIterator();

        while (linkedList.size() >1){

            //moving forward in the list numberOfPasses time to land on the person to remove
            for(int i=0; i < numberOfPasses; i++){

                //checkin if there is a next element in the list where the iterator is pointing at
                // if not we "wrap around" the list aka start over.
                // iterator starts BEFORE the first element, when we call next() it goes to the firs element
                if (!iterator.hasNext()){
                    iterator = linkedList.listIterator();
                }
                // "Returns the next element in the list and advances the cursor position." doc.
                iterator.next();
            }

            //"Removes from the list the last element that was returned by next() or previous()" doc.
            // removing the person we point at after int "numberOfPasses"
            iterator.remove();
            //in case of removing the last person in the list we wrap over to the start of the list
            if(!iterator.hasNext()){
                iterator = linkedList.listIterator();
            }
        }
        Integer soleSurvivor = linkedList.get(0);

        return soleSurvivor;
    }


}

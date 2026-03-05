import java.util.LinkedList;

public class Hashing {

    public static void main(String[] args) {

        int[] inputsArray = {4371,1323,6173,4199,4344,9679,1989};

        separateChaining(inputsArray);
        System.out.println();

        linearProbing(inputsArray);
        System.out.println();

        quadraticProbing(inputsArray);
    }

    public static int hashMethod(int value) {
        return value % 10;
    }

    /*
    TASK 2-b
    Take 1 step forward until we find an empty position
    sequentiall
     */
    public static void linearProbing(int[] inputsArray) {
        Integer[] array = new Integer[10];

        for (int value : inputsArray) {
            int index = hashMethod(value);

            while (array[index] != null) {
                index = (index + 1) % 10;
            }

            array[index] = value;
        }

        System.out.println("Linear Probing Table:");
        for (int i = 0; i < 10; i++)
            System.out.println(i + " -> " + array[i]);
    }

    /*
    TASK 2-c
    Take quadratic steps until we find a free position
    i^2 --> 1^2, 2^2, 3^2, 4^2....
    i^2 --> 1, 4, 9, 16 ...
     */
    public static void quadraticProbing(int[] inputsArray) {
        Integer[] array = new Integer[10];

        for (int value : inputsArray) {
            int index = hashMethod(value);
            int i = 1;

            while (array[index] != null) {
                index = (hashMethod(value) + i * i) % 10;
                i++;
            }

            array[index] = value;
        }

        System.out.println("Quadratic Probing Table:");
        for (int i = 0; i < 10; i++)
            System.out.println(i + " -> " + array[i]);
    }

    /*
    TASK 2-a
    Separate chaining: instead of putting the values into the array directly, we use a linkedlist so it is
    possible to add more than one value to a spot in the array.
     */
    public static void separateChaining(int[] inputsArray) {
        //an array that will hold linkedlists
        LinkedList<Integer>[] arrayToHoldLinkedLists = new LinkedList[10];

        //creating a new LinkedList for each position in the array
        for (int i = 0; i < 10; i++)
            arrayToHoldLinkedLists[i] = new LinkedList<>();

        for (int value : inputsArray)
            arrayToHoldLinkedLists[hashMethod(value)].add(value);

        System.out.println("Separate Chaining Table:");
        for (int i = 0; i < 10; i++)
            System.out.println(i + " -> " + arrayToHoldLinkedLists[i]);
    }

    /*
    TASK 2-d
    Discuss the complexity:

    There are three ways to solve collision issues.

    Separation chaining -> LinkedList in each slot of the array so that it is possible to store more values in a slot.
        - time complexity ranges from O(1) to O(n) depending on the distribution.
        - if items are distrtibuted well then O(1)
        - if a lot or all elements are hashed into the same index then O(n)

    Linear Probing -> Next available slot is checked and the item is stored in there in case of a collison. one step at a time, sequentially.
        - time complexity depends on the fullness of the array / collisions
        - it can be O(n) if there are a lot of items

    Quadratic probing -> steps are further away from each other. we take steps like 1, 4, 9, 16 ...
        - time complexity depends on the fullness / collisions again but can be
        - O(n)
     */



    /*
    TASK 2-e
    Rehashing table to double size:

    The original table size aka array size is 10 (mod 10)
    If we double it it will be h(x) = x mod 20

    When we double the size of the table the amount of possible spaces / indexes in the arrray
    will also change because the mod of the same number will now be different:
    x mod 10 can only possibly have these indexes: 0,1,2,3,4,5,6,7,8,9
    x mod 20 can have the following: 0,1,2,3,...,18,19 (modulo 20 returns a value between 0 and 19)


    Load factor = number of items / table size
    We do rehashing if load factor is more than 75%

    We rehash to reduce collisions.


    h(x) = x mod 10
    Value           value mod 10            result
    --------------------------------------------------------
    4371            4371 mod 10               1
    1323            1323 mod 10               3
    6173            6173 mod 10               3 -collision-
    4199            4199 mod 10               9 -collison-
    4344            4344 mod 10               4
    9679            9679 mod 10               9 -collision-
    1989            1989 mod 10               9 -collision-

    ORIGINAL ARRAY/HASH TBL
    Index           values
    ------------------------------
    0               null
    1               4371
    2               null
    3               1323, 6173
    4               4344
    5               null
    6               null
    7               null
    8               null
    9               4199, 9679, 1989





    h(x) = x mod 20
    Value           value mod 20             result
    -------------------------------------------------
    4371            4371 mod 20               11
    1323            1323 mod 20               3
    6173            6173 mod 20               13
    4199            4199 mod 20               19 -collision-
    4344            4344 mod 20               4
    9679            9679 mod 20               19 -collision-
    1989            1989 mod 20               9

    NEW ARRAY/HASH TBL
    Index           values
    ------------------------------
    0               null
    1               null
    2               null
    3               1323
    4               4344
    5               null
    6               null
    7               null
    8               null
    9               1989
    10              null
    11              4371
    12              null
    13              6173
    14              null
    15              null
    16              null
    17              null
    18              null
    19              4199, 9679


     */

    /*
    TASK 2-f
    Discussing other rehashing functions

    ?
     */

}

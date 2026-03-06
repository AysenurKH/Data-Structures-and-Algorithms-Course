import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordPuzzleTask {

    /*

    The improved version of the word puzzle algorithm should:

        - store ALL WORDS and ALL PREFIXES of each word in the hash table.
        - for each "cell" in the grid scan EIGHT directions (up, down, right, left, diagonal X)
        - we have to build the word letter by letter
        - if the word we are scanning in the table is not even in the tbl as a prefix we stop scanning


    Dictionary words: this, two, fat, that
    Prefixes: t, th, thi, this, tw, two, f, fa, fat, tha, that

    We store both bc if we start building a word that is like : "tg" then we know it is NOT a prefix and
    we can stop scanning in that direction immediately. This saves time!

    We scan every grid cell for all 8 possible directions. (0,0)
    Every time we add a letter while building the word we check if it is a prefix or a complete word.

    THE GENERAL IDEA:
    -for each cell in grid
        -for each direction (8)
            -build word letter by letter
                -if not prefix : stop
                -if word : print


    The time complexity will be O( number of rows in the puzzle * number of columns in pzz * maxWordLength )

    R = number of rows in the puzzle
    C = number of columns in the puzzle
    W = number of words in the dictionary
    L = maximum length of a word in the dictionary

    The TOTAL TIME CPLX OF THE PROGRAM:
    1) dictionary construction: O( W * L * L)
    2) grid search -scan every grid and check 8 dir- aka solve(): O(R * C)
    3) building str searchDirection(): O(L *L)
    O ( (W * L * L) + (R * C * L * L)) --> O(W*L^2   +   R*C*L^2)

     */

    // Multidimentional array AKA an array that contains other arrays in its indexes. Creates a grid.
    // int[][] array = { {1, 2 ,3} , {3, 6, 8} }; first row -> {1, 2, 3} second row -> {3, 6, 8}
    private char[][] grid;
    private int rows;
    private int columns;

    //Using a hashset bc it has O(1) lookup time, we could have used an arraylist but that has O(n) timecpx.
    // we store complete words in here
    private Set<String> dictionary = new HashSet<>();

    // for storing the prefixes
    private Set<String> prefixes = new HashSet<>();

    /*
    Eight possible movement directons:

    (-1,-1) up left
    (-1,0)  up
    (-1,1)  up right
    (0,-1)  left
    (0,1)   right
    (1,-1)  down left
    (1,0)   down
    (1,1)   down right
     */
    private static final int[] dx = {-1,-1,-1,0,0,1,1,1};
    private static final int[] dy = {-1,0,1,-1,1,-1,0,1};

    public WordPuzzleTask(char[][] grid, List<String> words) {
        this.grid = grid;
        // grid dimentions
        this.rows = grid.length;
        this.columns = grid[0].length;

        buildDictionary(words);
    }

    //O( nr of words in dictionary * (max word length in dict)^2) -> O( W * L * L)
    private void buildDictionary(List<String> words) {

        // runs nr of words in dict times --> O(W)
        // the list of complete words we get through the constructor is looped and added to the dictionary obj.
        for(String word : words) {
            dictionary.add(word);

            // runs max word length times --> O(L)
            // creating prefixs from the complete words: t, th, thi ,this
            for(int i = 1; i <= word.length(); i++) {

                //substring created a new str with lenth i --> O(L)
                //storing the prefixes. example: substring (0,2) = th
                prefixes.add(word.substring(0, i));
            }
        }
    }

    //O(R * C * 1)
    //starting the scanning
    public void solve() {

        // runs nr of rows in pzz --> O(R)
        //looping through the rows
        for(int r = 0; r < rows; r++) {
            //runs nr of colmn in pzz --> O(C)
            //loop columns. this visits every cell
            for(int c = 0; c < columns; c++) {

                //runs 8 times --> O(1)
                //searching all directions
                for(int dir = 0; dir < 8; dir++) {

                    //we call this 8 times
                    searchDirection(r, c, dir);
                }

            }
        }

    }

    //O(L * L) --> O(L^2)
    //searching one direction at a time
    // builds str up to length L
    private void searchDirection(int r, int c, int dir) {

        StringBuilder sb = new StringBuilder();

        int x = r;
        int y = c;

        // runs max word length --> O(L)
        // keeps the scanning within the grid
        while(x >= 0 && x < rows && y >= 0 && y < columns) {

            // add a letter: t-th-thi
            sb.append(grid[x][y]);

            // creating a new str --> O(L)
            //convert it to a str
            String current = sb.toString();

            // if the current is not even a prefix, stop scanning immediately. saves time
            if(!prefixes.contains(current))
                return;

            // word found, check if it is a complete word
            if(dictionary.contains(current)) {
                System.out.println("Found word: " + current + " at (" + r + "," + c + ")");
            }

            //this increases the direction and moves to the next cell 0,1 --> 0,2 ---> 0,3
            x += dx[dir];
            y += dy[dir];
        }
    }

    public static void main(String[] args) {

        //creating defining the grid and puzzle
        char[][] puzzle = {
                {'t','h','i','s'},
                {'w','a','t','s'},
                {'o','a','h','g'},
                {'f','g','d','t'}
        };

        List<String> words = Arrays.asList(
                "this", "two", "fat", "that"
        );

        WordPuzzleTask solver = new WordPuzzleTask(puzzle, words);
        solver.solve();
    }



}

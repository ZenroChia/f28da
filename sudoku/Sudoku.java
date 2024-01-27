package sudoku;

public class Sudoku {
	// Note: SIZE must be a square number
    private static final int SIZE = 9;
    private int[][] board;

    public Sudoku(int[][] board) {
        this.board = board;
        // Check that SIZE is a square number
        int root_of_size = (int)Math.sqrt(SIZE);
        if (root_of_size * root_of_size != SIZE) {
        	throw new RuntimeException("SIZE is not a square number");
        }
    }

    // Fills out board as long as the starting configuration is a valid Sudoku.
    // Yields true if it succeeds in filling out the board with a new conflict, false otherwise.
    public boolean solve() {
        // TODO: Implement
        
    }

    // Checks whether we can add num to the Sudoku at position (row, col)
    private boolean isValid(int row, int col, int num) {
        return !usedInRow(row, num) &&
               !usedInColumn(col, num) &&
               !usedInBox(row - row % 3, col - col % 3, num);
    }

    private boolean usedInRow(int row, int num) {
        for (int col = 0; col < SIZE; col++) {
            if (board[row][col] == num) {
                return true;
            }
        }
        return false;
    }

    private boolean usedInColumn(int col, int num) {
        for (int row = 0; row < SIZE; row++) {
            if (board[row][col] == num) {
                return true;
            }
        }
        return false;
    }

    private boolean usedInBox(int startRow, int startCol, int num) {
    	int side = (int)Math.sqrt(SIZE);
        for (int row = 0; row < side; row++) {
            for (int col = 0; col < side; col++) {
                if (board[row + startRow][col + startCol] == num) {
                    return true;
                }
            }
        }
        return false;
    }

    public void printSolution() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] sudokuBoard = {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };


        Sudoku solver = new Sudoku(sudokuBoard);
        if (solver.solve()) {
            System.out.println("Sudoku solved successfully:");
            solver.printSolution();
        } else {
            System.out.println("No solution exists.");
        }
    }
}

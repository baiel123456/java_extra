import java.util.Scanner;
import java.util.Random;
class Battleship {

    // One Scanner for the whole program (two Scanners on System.in can lose input)
    static Scanner sc = new Scanner(System.in);

    static void fillWater(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                board[i][j] = '~';
            }
        }
    }

    static void printBoard(char[][] board, boolean hideShips) {
        System.out.print("  ");
        for (int i = 0; i < board[0].length; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        for (int i = 0; i < board.length; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < board[i].length; j++) {
                char cell = board[i][j];
                if (hideShips && cell == 'S') {
                    System.out.print("~ ");
                } else {
                    System.out.print(cell + " ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    // Reads one whole number. Returns -1 for anything that is not a number,
    // so bad input is rejected instead of crashing the program.
    static int readInt() {
        while (!sc.hasNextInt()) {
            if (!sc.hasNext()) {
                System.out.println("Input ended. Goodbye.");
                System.exit(0);
            }
            sc.next(); // throw away the word that is not a number
            return -1;
        }
        return sc.nextInt();
    }

    static void placePlayerShip(char[][] board) {
        int place = 0;
        while (place < 3) {
            printBoard(board, false);
            System.out.println("Place ship " + (place + 1) + " of 3. Enter Row and Column (0-9):");
            int row = readInt();
            int col = readInt();
            if (row < 0 || row > 9 || col < 0 || col > 9) {
                System.out.println("Invalid Input");
            } else if (board[row][col] == 'S') {
                System.out.println("You already took this cell");
            } else {
                board[row][col] = 'S';
                place++;
                System.out.println("Ship placed at row " + row + " column " + col);
            }
        }
    }

    static void PCplaceShip(char[][] board, Random rnd) {
        int placed = 0;
        while (placed < 3) {
            int row = rnd.nextInt(10);
            int col = rnd.nextInt(10);
            if (board[row][col] != 'S') {
                board[row][col] = 'S';
                placed++;
            }
        }
    }

    static boolean shoot(char[][] board, int row, int col) {
        if (board[row][col] == 'S') {
            board[row][col] = 'X';
            return true;
        } else {
            board[row][col] = 'o';
            return false;
        }
    }

    static boolean alreadyShot(char[][] board, int row, int col) {
        return board[row][col] == 'X' || board[row][col] == 'o';
    }

    public static void main(String[] args) {
        Random rnd = new Random();
        char[][] playerboard = new char[10][10];
        char[][] computerboard = new char[10][10];
        int playerShips = 3;
        int computerShips = 3;
        int validShots = 0;
        int computerShots = 0;

        fillWater(playerboard);
        fillWater(computerboard);
        System.out.println("=== BATTLESHIP ===");
        placePlayerShip(playerboard);
        PCplaceShip(computerboard, rnd);

        while (playerShips > 0 && computerShips > 0) {
            System.out.println("Your Board:");
            printBoard(playerboard, false);
            System.out.println("Computer board:");
            printBoard(computerboard, true);

            // player turn: invalid or repeated shots do not lose the turn
            int r, c;
            while (true) {
                System.out.println("Enter Row and Column:");
                r = readInt();
                c = readInt();
                if (r < 0 || r > 9 || c < 0 || c > 9) {
                    System.out.println("Invalid Input");
                } else if (alreadyShot(computerboard, r, c)) {
                    System.out.println("Already Shot");
                } else {
                    break;
                }
            }
            validShots++;

            System.out.println("Your shot: row " + r + ", column " + c);
            if (shoot(computerboard, r, c)) {
                computerShips--;
                System.out.println("Hit! Computer ships left: " + computerShips);
            } else {
                System.out.println("Miss");
            }
            if (computerShips == 0) {
                break;
            }

            // computer turn: keep picking until it finds a cell it has not shot yet
            int r2, c2;
            do {
                r2 = rnd.nextInt(10);
                c2 = rnd.nextInt(10);
            } while (alreadyShot(playerboard, r2, c2));
            computerShots++;

            System.out.println("Computer shot: row " + r2 + ", column " + c2);
            if (shoot(playerboard, r2, c2)) {
                playerShips--;
                System.out.println("Hit! Your ships left: " + playerShips);
            } else {
                System.out.println("Miss");
            }
            System.out.println();
        }

        // game over (after the loop, not inside it)
        System.out.println();
        System.out.println("Game over");
        System.out.println("Your Board:");
        printBoard(playerboard, false);
        System.out.println("Computer board:");
        printBoard(computerboard, false);
        if (computerShips == 0) {
            System.out.println("You Win!");
        } else {
            System.out.println("Computer wins");
        }
        System.out.println("Your valid shots: " + validShots);
        System.out.println("Computer valid shots: " + computerShots);
    }
}

import java.util.Scanner;

public class mazeexplorer {

    // One Scanner for the whole program
    static Scanner sc = new Scanner(System.in);

    // 0 = path, 1 = wall, 2 = exit
    static void printMaze(int[][] maze, int pr, int pc) {
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                if (i == pr && j == pc) {
                    System.out.print("P ");
                } else if (maze[i][j] == 1) {
                    System.out.print("# ");
                } else if (maze[i][j] == 2) {
                    System.out.print("E ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    // Reads one command. Ends the game cleanly if input runs out.
    static String readCommand() {
        if (!sc.hasNextLine()) {
            System.out.println("Input ended. Goodbye.");
            System.exit(0);
        }
        return sc.nextLine().trim().toLowerCase();
    }

    static boolean inside(int[][] maze, int row, int col) {
        return row >= 0 && row < maze.length && col >= 0 && col < maze[0].length;
    }

    static boolean isWall(int[][] maze, int row, int col) {
        return maze[row][col] == 1;
    }

    static boolean isExit(int[][] maze, int row, int col) {
        return maze[row][col] == 2;
    }

    public static void main(String[] args) {
        int[][] maze = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 1, 0, 1},
                {1, 0, 1, 0, 1, 0, 1},
                {1, 0, 1, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 1, 2, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };
        int pr = 1;   // player row
        int pc = 1;   // player column
        int moves = 0;
        boolean quit = false;

        System.out.println("=== MAZE EXPLORER ===");
        System.out.println("Legend: # wall, . path, E exit, P player");
        System.out.println("Commands: up, down, left, right, exit");

        while (!isExit(maze, pr, pc)) {
            printMaze(maze, pr, pc);
            System.out.println("Moves: " + moves);

            // keep asking until the move is valid; bad moves change nothing
            int nr, nc;
            String cmd;
            while (true) {
                System.out.println("Move:");
                cmd = readCommand();
                nr = pr;
                nc = pc;
                if (cmd.equals("up")) {
                    nr--;
                } else if (cmd.equals("down")) {
                    nr++;
                } else if (cmd.equals("left")) {
                    nc--;
                } else if (cmd.equals("right")) {
                    nc++;
                } else if (cmd.equals("exit")) {
                    break;
                } else {
                    System.out.println("Invalid Input");
                    continue;
                }
                if (!inside(maze, nr, nc)) {
                    System.out.println("Outside the maze");
                } else if (isWall(maze, nr, nc)) {
                    System.out.println("Wall! You stay in place");
                } else {
                    break;
                }
            }
            if (cmd.equals("exit")) {
                quit = true;
                break;
            }

            pr = nr;
            pc = nc;
            moves++;
            System.out.println("Player moves one cell " + cmd);
        }

        // game over
        System.out.println();
        System.out.println("Game over");
        printMaze(maze, pr, pc);
        if (quit) {
            System.out.println("You quit before the exit");
        } else {
            System.out.println("You Win! You reached the exit");
        }
        System.out.println("Successful moves: " + moves);
    }
}

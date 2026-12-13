import java.util.Scanner;
import java.util.Random;
class Battleship {

    static  void  fillWater(char[][] board) {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                board[i][j] = '~';
            }
        }
    }
    static  void printBoard(char[][] board, boolean hideShips) {

        System.out.print(" ");
        for (int i = 0; i<board[0].length; i++) {
            System.out.print(" "+i);
        }
        System.out.println();
        for (int i = 0; i < board.length; i++) {
            System.out.print(i+" ");
            for (int j = 0; j < board[i].length; j++) {
                char cell = board[i][j];
                if (hideShips && cell =='S'){
                    System.out.print("~ ");
                }
                else{
                    System.out.print(cell+" ");
                }

            }
            System.out.println();
        }
        System.out.println();
    }
    static void placePlayerShip(char[][] board) {
        Scanner sc = new Scanner(System.in);
        int place=0;
        while(place<3){
            System.out.println("Row and Column");
           int row = sc.nextInt();
            int col = sc.nextInt();
            if(row<0 || row>9 || col<0 || col>9){
                System.out.println("Invalid Input");
                continue;
            }
            else if(board[row][col]=='S'){
                System.out.println("You already took this cell");
            }
            else{
                board[row][col] = 'S';
                place++;
            }
        }}

    static void PCplaceShip(char[][] board, Random rnd) {
        int placed=0;
        while(placed<3){
        int row=rnd.nextInt(10);
        int col=rnd.nextInt(10);
        if(board[row][col]!='S'){
            board[row][col] = 'S';
            placed++;
        }

    }

    }
    static boolean shoot(char[][] board, int row, int col) {
    if (board[row][col]=='S'){
        board[row][col] = 'X';
        return true;
    }
    else {
        board[row][col] = 'o';
        return false;
    }
    }
static boolean alreadyShot(char[][] board, int row , int col){
    return board[row][col] == 'X' || board[row][col] == 'o';
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Random rnd = new Random();
    char[][] playerboard = new char[10][10];
    char[][] computerboard = new char[10][10];
    int playerShips = 3;
    int computerShips = 3;
    int validShots = 0;
    fillWater(playerboard);
    fillWater(computerboard);
    placePlayerShip(playerboard);
    PCplaceShip(computerboard,rnd);

    while(playerShips > 0 && computerShips > 0) {
        System.out.println("Your Board:");
        printBoard(playerboard, false);
        System.out.println("Computer board:");
        printBoard(computerboard, true);


        int r, c;
        while (true) {
            System.out.println("Enter Row and Column:");
            r = sc.nextInt();
            c = sc.nextInt();
            if (r < 0 || r > 9 || c < 0 || c > 9) {
                System.out.println("Invalid Input");
            } else if (alreadyShot(computerboard, r, c)) {
                System.out.println("Already Shot");

            } else {
                break;
            }

        }
        validShots++;

        if (shoot(computerboard, r, c)) {
            System.out.println("Hit!");

            computerShips--;
        } else {
            System.out.println("Miss");
        }
        if (computerShips == 0) {
            break;
        }

    }
    //comp
    int r2, c2;
    r2=rnd.nextInt(10);
    c2=sc.nextInt(10);
    while(alreadyShot(playerboard, r2, c2)){
        System.out.println("Computer shot : row"+r2+ " column "+c2 );
        if(shoot(playerboard, r2, c2)){
            System.out.println("Hit");
            playerShips--;
        }
        else{
            System.out.println("Miss");
        }
        System.out.println();
    }
    System.out.println();
    System.out.println("Game over");
    printBoard(playerboard, false);
    printBoard(computerboard, false);
    if (playerShips > 0) {
        System.out.println("You Win!");
    }
    else{
        System.out.println("Computer wins");
    }
    System.out.println("Your valid shots: " +validShots);

    }
    }

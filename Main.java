import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        // 3x3 board
        char[][] board = new char[3][3];
        for(int row = 0; row < board.length; row++){
            for(int col = 0; col < board[row].length; col++){
                board[row][col] = ' ';
            }
        }

        //Player one
        char player = 'X';

        //Game over condition initilly it will be true
        boolean gameOver = false;

        // For taking input
        Scanner scanner = new Scanner(System.in);

        while(!gameOver){
            // print board before each move
            printBoard(board);

            System.out.println("Player " + player + " enter: ");

            // Input the postion of player
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            // check for position is empty or not
            if(board[row][col] == ' '){
                // place the player at empty position
                board[row][col] = player;
                gameOver = haveWon(board, player);

                // check for game over
                if(gameOver){
                    System.out.println("Player " + player + " has won");
                } else {
                    // if game is not over switch the player
                    player = (player == 'X') ? 'O' : 'X';
                }

            } else {
                // print if the position is not empty
                System.out.println("Invalid move");
            }
        }

        // print board after the game ends
        printBoard(board);
    }

    // Check whether the player wins or not.
    public static boolean haveWon(char[][] board, char player){
        // check the rows
        for(int row = 0; row < board.length; row++){
            if(board[row][0] == player && board[row][1] == player && board[row][2] == player){
                return true;
            }
        }

        // check for colomn 
        for(int col = 0; col < board[0].length; col++){
            if(board[0][col] == player && board[1][col] == player && board[2][col] == player){
                return true;
            }
        }

        // check for diagonal
        if(board[0][0] == player && board[1][1] == player && board[2][2] == player){
            return true;
        }

        if(board[0][2] == player && board[1][1] == player && board[2][0] == player){
            return true;
        }

        return false;
    }

    public static void printBoard(char[][] board){
        for(int row = 0; row < board.length; row++){
            for(int col = 0; col < board[row].length; col++){
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
        }
    }
}
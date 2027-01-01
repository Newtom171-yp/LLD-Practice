import java.util.*;

public class TicTacToeGame {
    Deque<Player> players;
    Board gameBoard;
    Player winner;

    public void initializeGame(){

        //Creating 2 Players
        players = new LinkedList<>();

        //Player 1
        PlayingPieceX crossPiece = new PlayingPieceX();
        Player player1 = new Player("Player 1", crossPiece);

        //Player 2
        PlayingPieceO noughtPiece = new PlayingPieceO();
        Player player2 = new Player("Player 2", noughtPiece);

        players.add(player1);
        players.add(player2);

        //Initialize Board of size 3
        gameBoard = new Board(3);
    }

    public GameStatus startGame(){
        boolean noWinner = true;

        while(noWinner){
            //Remove the player whose turn it is and put the player in the list back
            Player currentPlayer = players.removeFirst();

            //Get the free space from the board
            gameBoard.printBoard();
            List<int[]> freeSpaces = gameBoard.getFreeCells();
            if (freeSpaces.isEmpty()){
                noWinner = false;
                continue;
            }

            //Read the user input
            System.out.println("Player: " + currentPlayer.name + " - Please enter [row, column]: ");
            Scanner inputScanner = new Scanner(System.in);
            String s = inputScanner.nextLine();
            String[] values = s.split(",");
            int inputRow = Integer.valueOf(values[0]);
            int inputCol = Integer.valueOf(values[1]);

            //Place the piece on the board
            boolean validMove = gameBoard.addPiece(inputRow, inputCol, currentPlayer.playingPiece);
            if(!validMove){
                //Invalid Move: Player can not insert the piece into this cell, player has to choose another cell
                System.out.println("Incorrect position chose, try again!");
                players.addFirst(currentPlayer);
                continue;
            }
            players.addLast(currentPlayer); //Add the player back to the list of players

            //Check if the valid move is a winning move or not
            boolean isWinner = checkForWinner(
                    inputRow,
                    inputCol,
                    currentPlayer.playingPiece.pieceType
            );
            if(isWinner){
                gameBoard.printBoard();
                winner = currentPlayer;
                return GameStatus.WIN;
            }
        }
        return GameStatus.DRAW;
    }

    public boolean checkForWinner(int row, int col, PieceType pieceType){
        boolean rowMatch = true;
        boolean colMatch = true;
        boolean diagonalMatch = true;
        boolean antiDiagonalMatch = true;

        //Check Row
        for(int i = 0; i < gameBoard.size; i++){
            if(gameBoard.board[row][i] == null || gameBoard.board[row][i].pieceType != pieceType){
                rowMatch = false;
                break;
            }
        }

        //Check Column
        for(int i = 0; i < gameBoard.size; i++){
            if(gameBoard.board[i][col] == null || gameBoard.board[i][col].pieceType != pieceType){
                colMatch = false;
                break;
            }
        }

        //Check Diagonal
        for(int i = 0, j = 0; i < gameBoard.size; i++, j++){
            if(gameBoard.board[i][i] == null || gameBoard.board[i][i].pieceType != pieceType){
                diagonalMatch = false;
                break;
            }
        }

        //Check Anti-Diagonal
        for(int i = 0, j = gameBoard.size - 1; i < gameBoard.size; i++, j--){
            if(gameBoard.board[i][j] == null || gameBoard.board[i][j].pieceType != pieceType){
                antiDiagonalMatch = false;
                break;
            }
        }

        return rowMatch || colMatch || diagonalMatch || antiDiagonalMatch;
    }
}
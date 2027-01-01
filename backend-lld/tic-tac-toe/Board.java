import java.util.*;

public class Board {

    public int size;
    public PlayingPiece[][] board;

    public Board(int size){
        this.size = size;
        board = new PlayingPiece[size][size];
    }

    public boolean addPiece(int row, int col, PlayingPiece piece){
        if(board[row][col] == null){
            board[row][col] = piece;
            return true;
        }
        return false;
    }

    public List<int[]> getFreeCells() {
        List<int[]> freeCells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == null) {
                    freeCells.add(new int[]{i, j});
                }
            }
        }
        return freeCells;
    }

    public void printBoard(){
        for(int i=0; i<size; i++){
            for(int j=0; j<size; j++){
                if(board[i][j] == null){
                    System.out.print(" ");
                }else{
                    System.out.print(board[i][j].pieceType + " ");
                }
                System.out.println(" | ");
            }
            System.out.println();
        }
    }
}
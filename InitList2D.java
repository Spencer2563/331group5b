/*
 * Activity 3.3.1
 */
public class InitList2D
{
  public static void main(String[] args)
  {
    String[][] board = { {"close", "quarter"},
                        {"moon", "rock"},
                        {"band", "stand"},
                        {"out", "shine"}  }; 
    System.out.println(board[0]);
    for (int r = 0; r<board.length; r++){
        for (int c = 0; c<board[r].length; c++){
            if ( r == 0 && c == 0){
                board[r][c] = "fourth";
            }
            System.out.println(board[r][c]);
        }
        //System.out.println(board[r]);
        int[][][][][][] test = new int[3][3][1][9][7][18];
        
    }
 }
}

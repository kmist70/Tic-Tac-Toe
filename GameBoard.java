// represents a TicTacToe game board
public class GameBoard {

  private String[][] game;

  public GameBoard(String[][] game) {
    this.game = game;
  }

  // accessor method for the 2D array of the game
  public String[][] getBoard() {
    return game;
  }

  // creates the game board and stores it
  public void createBoard() {
    String[][] temp = new String[3][3];
    
    for (int i = 0; i<temp.length; i++) {
      for (int j = 0; j<temp[0].length; j++) {
        temp[i][j] = "-";
      }
    }
    
    game = temp;
  }

  // prints the game board
  public void printBoard() {
    for (int i = 0; i<game.length; i++) {
      for (int j = 0; j<game[0].length; j++) {
        System.out.print(game[i][j] + " ");
      }
      System.out.println();
    }
  }

  // checks for a tie
  public boolean isTie() {
    TicTacToe toCheck = new TicTacToe();
    
    for (int i = 0; i<game.length; i++) {
      for (int j = 0; j<game[0].length; j++) {
        if (game[i][j].equals("-")) {
          return false;
        }
      }
    }
    if (toCheck.checkWinner(game, "X") == false && toCheck.checkWinner(game, "O") == false) {
      return true;
    }
    return false;
  }

  // updates the game board after a symbol is placed
  public void updateBoard(String[][] g) {
    game = g;
  }
  
}
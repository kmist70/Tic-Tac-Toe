import java.util.Scanner;

// represents a TicTacToe game
public class TicTacToe {

  Scanner insideUI = new Scanner(System.in);

  // class constructor without parameter
  public TicTacToe() {
    
  }

  // checks all cases for a winner
  public boolean checkWinner(String[][] a, String s) {
    if (checkHorizontal(a,s) == true) {
      return true;
    }
    else if (checkVertical(a,s) == true) {
      return true;
    }
    else if (checkDiagonal(a,s) == true) {
      return true;
    }
    else {
      return false;
    }
  }
  
  // checks if any row has the same symbol (which concludes a win)
  private boolean checkHorizontal(String[][] board, String symbol) {
    if (board[0][0].equals(symbol) && board[0][1].equals(symbol) && board[0][2].equals(symbol)) {
      return true;
    }
    else if (board[1][0].equals(symbol) && board[1][1].equals(symbol) && board[1][2].equals(symbol)) {
      return true;
    }
    else if (board[2][0].equals(symbol) && board[2][1].equals(symbol) && board[2][2].equals(symbol)) {
      return true;
    }
    else {
      return false;
    }
  }

  // checks if any column has the same symbol (which concludes a win)
  private boolean checkVertical(String[][] board, String symbol) {
    if (board[0][0].equals(symbol) && board[1][0].equals(symbol) && board[2][0].equals(symbol)) {
      return true;
    }
    else if (board[0][1].equals(symbol) && board[1][1].equals(symbol) && board[2][1].equals(symbol)) {
      return true;
    }
    else if (board[0][2].equals(symbol) && board[1][2].equals(symbol) && board[2][2].equals(symbol)) {
      return true;
    }
    else {
      return false;
    }
  }

  // checks if any diagonal has the same symbol (which concludes a win)
  private boolean checkDiagonal(String[][] board, String symbol) {
    if (board[0][0].equals(symbol) && board[1][1].equals(symbol) && board[2][2].equals(symbol)) {
      return true;
    }
    else if (board[0][2].equals(symbol) && board[1][1].equals(symbol) && board[2][0].equals(symbol)) {
      return true;
    }
    else {
      return false;
    }
  }

  // plays the game until player quits (recursive if outside the while loop)
  public void playGame(Player a, Player b, int c, int d) {
    String[][] z = new String[3][3];
    GameBoard theBoard = new GameBoard(z);
    boolean again = true;
    boolean isWinner = false;
    int aWins = c;
    int bWins = d;
    
    while (again == true && isWinner == false) {
      theBoard.createBoard();
      theBoard.printBoard();

      for (int i = 1; i<3; i++) {
        // Move 1 & 3
        System.out.println("Player X make move");
        theBoard.updateBoard(a.placeSymbol(theBoard.getBoard(), a));
        System.out.println();
        theBoard.printBoard();
        System.out.println();
  
        // Move 2 & 4
        System.out.println("Player O make move");
        if (b instanceof EasyCom) {
          theBoard.updateBoard(((EasyCom)b).placeSymbol(theBoard.getBoard(), ((EasyCom)b)));
        }
        else if (b instanceof HardCom) {
          theBoard.updateBoard(((HardCom)b).placeSymbol(theBoard.getBoard(), ((HardCom)b)));
        }
        else {
          theBoard.updateBoard(b.placeSymbol(theBoard.getBoard(), b));
        }
        
        System.out.println();
        theBoard.printBoard();
        System.out.println();
      }


      // Move 5 (earliest a player can win)
      System.out.println("Player X make move");
      theBoard.updateBoard(a.placeSymbol(theBoard.getBoard(), a));
      System.out.println();
      theBoard.printBoard();
      System.out.println();

      if (checkWinner(theBoard.getBoard(), a.getSymbol())) {
        System.out.println("Player X wins");
        aWins++;
        isWinner = true;
        break;
      }


      // Move 6
      System.out.println("Player O make move");
      if (b instanceof EasyCom) {
        theBoard.updateBoard(((EasyCom)b).placeSymbol(theBoard.getBoard(), ((EasyCom)b)));
      }
      else if (b instanceof HardCom) {
        theBoard.updateBoard(((HardCom)b).placeSymbol(theBoard.getBoard(), ((HardCom)b)));
      }
      else {
        theBoard.updateBoard(b.placeSymbol(theBoard.getBoard(), b));
      }
        
      System.out.println();
      theBoard.printBoard();
      System.out.println();

      if (checkWinner(theBoard.getBoard(), b.getSymbol())) {
        System.out.println("Player O wins");
        bWins++;
        isWinner = true;
        break;
      }

      // Move 7
      System.out.println("Player X make move");
      theBoard.updateBoard(a.placeSymbol(theBoard.getBoard(), a));
      System.out.println();
      theBoard.printBoard();
      System.out.println();

      if (checkWinner(theBoard.getBoard(), a.getSymbol())) {
        System.out.println("Player X wins");
        aWins++;
        isWinner = true;
        break;
      }

      // Move 8
      System.out.println("Player O make move");
      if (b instanceof EasyCom) {
        theBoard.updateBoard(((EasyCom)b).placeSymbol(theBoard.getBoard(), ((EasyCom)b)));
      }
      else if (b instanceof HardCom) {
        theBoard.updateBoard(((HardCom)b).placeSymbol(theBoard.getBoard(), ((HardCom)b)));
      }
      else {
        theBoard.updateBoard(b.placeSymbol(theBoard.getBoard(), b));
      }
        
      System.out.println();
      theBoard.printBoard();
      System.out.println();

      if (checkWinner(theBoard.getBoard(), b.getSymbol())) {
        System.out.println("Player O wins");
        bWins++;
        isWinner = true;
        break;
      }

      // Move 9
      System.out.println("Player X make move");
      theBoard.updateBoard(a.placeSymbol(theBoard.getBoard(), a));
      System.out.println();
      theBoard.printBoard();
      System.out.println();

      if (checkWinner(theBoard.getBoard(), a.getSymbol())) {
        System.out.println("Player X wins");
        aWins++;
        isWinner = true;
        break;
      }
      else if (theBoard.isTie() == true) {
        System.out.println("Tie!");
      }


      // asks if the player would like to continue playing after a tie
      System.out.println("Would you like to play again? y/n");
      String choice = insideUI.next();

      if (!(choice.equals("y"))) {
        again = false;
      }
      else {
        System.out.println();
        isWinner = false;
      }
        
    }

    // asks if the player would like to continue playing after a winner is decided
    if (isWinner == true) {
      System.out.println("Player X has won " + aWins + " time(s)");
      System.out.println("Player O has won " + bWins + " time(s)");
      System.out.println("Would you like to play again? y/n");
      String choice = insideUI.next();

      if (!(choice.equals("y"))) {
        again = false;
      }
      else {
        System.out.println();
        playGame(a,b,aWins,bWins);
      }
    }



      
  }
  
}
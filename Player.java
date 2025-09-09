import java.util.Scanner;

// represents a Player
public class Player {

  private String symbol;
  Scanner insideUI = new Scanner(System.in);

  // Player class constructor with parameter
  public Player(String symbol) {
    this.symbol = symbol;
  }

  // accessor method for symbol
  public String getSymbol() {
    return symbol;
  }

  // places the Player's symbol in an area of the board
  public String[][] placeSymbol(String[][] g, Player p) {
    boolean isPlaced = false;
    while(!isPlaced) {
      System.out.println("Enter the row to place: ");
      int actualRow = insideUI.nextInt();
      System.out.println("Enter the column to place: ");
      int actualCol = insideUI.nextInt();
    
      int row = actualRow - 1;
      int col = actualCol - 1;

      if (g[row][col].equals("-")) {
        g[row][col] = p.getSymbol();
        isPlaced = true;
        return g;
      }
      else {
        System.out.println("This spot is already filled.\n");
      }
    }
    return null;

  }
  
}
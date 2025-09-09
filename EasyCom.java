// represents an Easy Bot
public class EasyCom extends Player {

  public EasyCom() {
    super("O");
  }

  // places the symbol on a random spot
  public String[][] placeSymbol(String[][] g, EasyCom e) {
    boolean isPlaced = false;
    while (!isPlaced) {
      int a = (int) (Math.random()*3);
      int b = (int) (Math.random()*3);
      
      if (g[a][b].equals("-")) {
        g[a][b] = getSymbol();
        isPlaced = true;
        return g;
      }
    }
    return null;
  }
  
}
// represents a Hard Bot
public class HardCom extends Player {

  public HardCom() {
    super("O");
  }

  public String[][] placeSymbol(String[][] g, HardCom h) {
    boolean isPlaced = false;
    int rowLoc = 0;
    int colLoc = 0;
    int rand = (int) (Math.random()*2 + 1);

    // takes the center space if it is empty
    if (g[1][1].equals("-")) {
      g[1][1] = "O";
      isPlaced = true;
      return g;
    }

    
    while(!isPlaced) {
      // checks for X in row 1
      for (int j = 0; j<3; j++) {
        if (g[0][j].equals("X")) {
          rowLoc = 0;
          colLoc = j;
        }
      }

      if (rowLoc == 0 && colLoc == 0) {
        if (g[1][0].equals("-") && rand == 1) {
          g[1][0] = "O";
          isPlaced = true;
          return g;
        }
        else if (g[0][1].equals("-") && rand == 2) {
          g[0][1] = "O";
          isPlaced = true;
          return g;
        }
      }
      else if (rowLoc == 0 && colLoc == 1) {
        if (g[0][0].equals("-") && rand == 1) {
          g[0][0] = "O";
          isPlaced = true;
          return g;
        }
        else if (g[0][2].equals("-") && rand == 2) {
          g[0][2] = "O";
          isPlaced = true;
          return g;
        }
      }
      else if (rowLoc == 0 && colLoc == 2) {
        if (g[0][1].equals("-") && rand == 1) {
          g[0][1] = "O";
          isPlaced = true;
          return g;
        }
        else if (g[1][2].equals("-") && rand == 2) {
          g[1][2] = "O";
          isPlaced = true;
          return g;
        }
      }

      // checks for X in row 2
      for (int j = 0; j<3; j++) {
        if (g[1][j].equals("X")) {
          rowLoc = 1;
          colLoc = j;
        }
      }
      
      if (rowLoc == 1 && colLoc == 0) {
        if (g[0][0].equals("-") && rand == 1) {
          g[0][0] = "O";
          isPlaced = true;
          return g;
        }
        else if (g[2][0].equals("-") && rand == 2) {
          g[2][0] = "O";
          isPlaced = true;
          return g;
        } 
      }
      // if X is in the center, O will be placed in a corner
      else if (rowLoc == 1 && colLoc == 1) {
        rand = (int) ((Math.random()*3) + 1);
        
        if (g[0][0].equals("-") && rand == 1) {
          g[0][0] = "O";
          isPlaced = true;
          return g;
        }
        else if (g[0][2].equals("-") && rand == 2) {
          g[0][2] = "O";
          isPlaced = true;
          return g;
        }
        else if (g[2][0].equals("-") && rand == 3) {
          g[2][0] = "O";
          isPlaced = true;
          return g;
        }
        else if (g[2][2].equals("-") && rand == 4) {
          g[2][2] = "O";
          isPlaced = true;
          return g;
        }
      }
      else if (rowLoc == 1 && colLoc == 2) {
        //rand = (int) (Math.random() + 1);
        if (g[0][2].equals("-") && rand == 1) {
          g[0][2] = "O";
          isPlaced = true;
          return g;
        }
        else if (g[2][2].equals("-") && rand == 2) {
          g[2][2] = "O";
          isPlaced = true;
          return g;
        }
      }

      // checks for X in row 3
      for (int j = 0; j<3; j++) {
        if (g[2][j].equals("X")) {
          rowLoc = 2;
          colLoc = j;
        }
      }

      if (rowLoc == 2 && colLoc == 0) {
        if (g[1][0].equals("-") && rand == 1) {
          g[1][0] = "O";
          isPlaced = true;
          return g;
        }
        else if (g[2][1].equals("-") && rand == 2) {
          g[2][1] = "O";
          isPlaced = true;
          return g;
        }
      }
      else if (rowLoc == 2 && colLoc == 1) {
        if (g[2][0].equals("-") && rand == 1) {
          g[2][0] = "O";
          isPlaced = true;
          return g;
        }
        else if (g[2][2].equals("-") && rand == 2) {
          g[2][2] = "O";
          isPlaced = true;
          return g;
        }
      }
      else if (rowLoc == 2 && colLoc == 2) {
        if (g[1][2].equals("-") && rand == 1) {
          g[1][2] = "O";
          isPlaced = true;
          return g;
        }
        else if (g[2][1].equals("-") && rand == 2) {
          g[2][1] = "O";
          isPlaced = true;
          return g;
        }
      }
    
    }

    return null;
  }
  
}
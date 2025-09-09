import java.util.Scanner;

public class GameRunner {
  public static void main(String[] args) {

    // creates a Scanner object for user inputs
    Scanner ui = new Scanner(System.in);
    Player P1 = new Player("X");

    // start up screen
    System.out.println("Welcome to Tic Tac Toe!");
    System.out.println("Would you like to hear the instructions? y/n");
    String tutorial = ui.next();

    // explains the rules
    if (tutorial.equals("y") || tutorial.equals("Y")) {
      System.out.print("The rules are simple: Place your symbol in a line of three. ");
      System.out.print("These lines can be arranged diagonally, in a row, or in a column.\n");
      System.out.println("The dashes represent empty spots on the board.\n");
    }
    
    System.out.println("How would you like to play?");
    System.out.println("a. Easy Computer \nb. Hard Computer \nc. Another Player");
    String a = ui.next();

    // makes the player select an option of how they would like to play
    boolean optionSelected = false;
    while (optionSelected != true) {
      if (a.equals("a")) {
        EasyCom P2 = new EasyCom();
        optionSelected = true;
        TicTacToe theGame = new TicTacToe();
        theGame.playGame(P1, P2, 0, 0);
      }
      else if (a.equals("b")) {
        HardCom P2 = new HardCom();
        optionSelected = true;
        TicTacToe theGame = new TicTacToe();
        theGame.playGame(P1, P2, 0, 0);
      }
      else if (a.equals("c")) {
        Player P2 = new Player("O");
        optionSelected = true;
        TicTacToe theGame = new TicTacToe();
        theGame.playGame(P1, P2, 0, 0);
      }
      else {
        System.out.println("Pick again!");
        a = ui.next();
      }
    }

    // End screen
    System.out.println("Thank you for playing!");
    
    // closes the Scanner object
    ui.close();
    
  }
}

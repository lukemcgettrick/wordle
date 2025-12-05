import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;


public class WordleGUI {

    private static WordleGame game;


    private static Box[][] rows = new Box[6][5];
    private static int currentRow = 0;
    private static int currentCol = 0;
    
    public static void main(String[] args) {

    game = new WordleGame("allowed-guesses.txt", "solutions.txt");
    System.out.println(game.getAnswer());

    JFrame frame = new JFrame("Wordle");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(400, 600);
    frame.setLayout(null);

    JPanel gridPanel = new JPanel();
    gridPanel.setLayout(new GridLayout(6, 5, 5, 5));
    gridPanel.setBounds(50, 50, 300, 360);

    // Create grid
    
    for (int i = 0; i < 6; i++) {
        for (int j = 0; j < 5; j++) {
            rows[i][j] = new Box();
            gridPanel.add(rows[i][j]);
        }
    }

    frame.add(gridPanel);
    frame.setVisible(true);

    frame.addKeyListener(new java.awt.event.KeyAdapter() {
        
    @Override
    public void keyPressed(java.awt.event.KeyEvent e) {
        int code = e.getKeyCode();

        if (code >= 'A' && code <= 'Z') {
            if (currentCol < 5) {
                char letter = Character.toUpperCase(e.getKeyChar());
                rows[currentRow][currentCol].setLetter(letter);
                currentCol++;
                } // end if

            } // end if



            else if (code == java.awt.event.KeyEvent.VK_BACK_SPACE) {
                if (currentCol > 0) {
                    currentCol--;
                    rows[currentRow][currentCol].setLetter(' ');
                }// end if

            }// end else if



            else if (code == java.awt.event.KeyEvent.VK_ENTER) {
                if (currentCol == 5) {
                    String guess = "";
                    for (int i = 0; i < 5; i++) {
                    guess += rows[currentRow][i].getLabel().getText();
                    } // end for

                    guess = guess.toLowerCase();

                    System.out.println("Answer raw: [" + game.getAnswer() + "]");
                    System.out.println("Answer char[0] code: " + (int)game.getAnswer().charAt(0));

                    if (!game.isValidGuess(guess)) {
                        // shake row
                        return;
                    }

                    

                    int[] results = game.checkGuess(guess);
                        for(int i = 0; i < 5; i++) {
                            if (results[i] == 2) rows[currentRow][i].setColor(Color.GREEN);
                            else if (results[i] == 1) rows[currentRow][i].setColor(Color.YELLOW);
                            else rows[currentRow][i].setColor(Color.GRAY);
                        } // end for
                    
                    currentRow++;
                    currentCol = 0;

                    if (game.isCorrect(guess)) {
                        // flip colors
                        frame.removeKeyListener(this);
                        return;
                    } // end if


                } // end if

            } // end else if

        } // end method

    }); // end keylistenter
    



    } // end main

} // end class
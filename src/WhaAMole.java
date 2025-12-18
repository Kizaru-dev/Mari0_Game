import javax.swing.*;
import java.util.Random;
import java.awt.*;
import java.awt.event.*;


public class WhaAMole {
    int boardWidth = 600;
    int boardHeight = 650; // 50px for the text panel on top
    JFrame frame = new JFrame("Mario : Whac A Mole");
    JLabel textLabel1 = new JLabel();
    JPanel textPane1 = new JPanel();
    JPanel boardPanel1 = new JPanel();

    JButton[] board = new JButton[9]; // Can Store 9 button in one Array .
    ImageIcon moleIcon;
    ImageIcon plantIcon;

    WhaAMole(){
        frame.setVisible(true); // show the window .
        frame.setSize(boardWidth,boardHeight); // size of the window .
        frame.setLocationRelativeTo(null); // set the location of the frame
        frame.setResizable(false);  // resize the window option to close or open
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // this add the closing button in the window  /
        frame.setLayout(new BorderLayout()); // This set the layout of the frame /

        textLabel1.setFont(new Font("Arial", Font.PLAIN,50));  // this define the font+ font_deisgn + size
        textLabel1.setHorizontalAlignment(JLabel.CENTER); // this make the label in the center of the screen .
        textLabel1.setText("Score 0"); // this set the text default to score 0 /.
        textLabel1.setOpaque(true); // This make the label to undo the transparent .

        textPane1.setLayout(new BorderLayout());
        textPane1.add(textLabel1);
        frame.add(textPane1,BorderLayout.NORTH);

        boardPanel1.setLayout(new GridLayout(3,3));
        boardPanel1.setBackground(Color.black);
        frame.add(boardPanel1);

//        plantIcon = new ImageIcon(getClass().getResource("./piranha.png"));
        // Finds the image file inside your project. // Looks for piranha.png relative to the current class.
        Image plantImg = new ImageIcon(getClass().getResource("./piranha.png")).getImage();
        plantIcon = new ImageIcon(plantImg.getScaledInstance(150,150, Image.SCALE_SMOOTH));

        Image moleImg = new ImageIcon(getClass().getResource("./monty.png")).getImage();
        moleIcon = new ImageIcon(moleImg.getScaledInstance(150,150, Image.SCALE_SMOOTH));

        for(int i = 0 ; i < 9 ; i++){ // Each loop creates a new , separate button .
            JButton tile = new JButton(); // Creates one new button in each loop iteration .
            board[i] = tile; // Stores the created button in to the array.
            boardPanel1.add(tile);  // Makes the button visible on the screen.
            // Without it . Button exists in memory . but won't appear in UI.
            tile.setIcon(moleIcon);


        }

    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Objects;
import java.util.Scanner;

/**
 * This class implements a basic Connect Four game using Java
 *  It creates 7x6 grid of buttons as tiles and manages the player's turns
 * and has win conditions to check for wins(vertical, horizontal, and diagonal).
 *
 *
 * @author 
 * @version
 **/


public class ConnectFour extends JFrame implements ActionListener
{
    /** This 2D array of buttons represents the game grid
     * that is indexed as columns(x) and rows(y). **/
    private JButton grid[][];

    /** This is a JLabel that displays turn information and win messages. */
    private JLabel status;

    /** This container holds all the components. */
    private Container contentPane;

    /** The is an integer that represents the number of columns on the board. */
    private int columns = 7;

    /** The is an integer that represents the number of rows on the board. */
    private int rows = 6;

    /** This is an integer that represents the pixel size for each button in the grid. */
    private int size = 100;

    /** This is an integer that repreents the current player (1 = PlayerOne, 2 = Player Two). */
    private int currentPlayer = 1;

    /** This is a boolean that shows if the game is still running, false if over. */
    private boolean gameActive = true;

    /**
     * This is a boolean that runs when the board is full with no winners, it tells us it is a draw game.
     */
    private boolean boardFull = true;

    /** This String represents the name of Player One */
    private String playerOne;

    /** This String represents the name of Player Two */
    private String playerTwo;



    /** This is method is th constructor for the ConnectFour class.
     * It will prompt players for their names, build the GUI, and set up the game board.
     **/
    public ConnectFour()
    {


        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Player One's Name:");
        playerOne = scanner.nextLine();

        System.out.println("Enter Player Two's Name:");
        playerTwo = scanner.nextLine();

        contentPane = getContentPane();
        contentPane.setLayout(null);
        contentPane.setBackground(Color.WHITE);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Welcome to The Connect Four Game, " + playerOne + " and " + playerTwo + ".");
        setSize(900, 800);
        setResizable(false);
        setLocation(400, 700);

        // This is the status label to show all the tus and winner
        status = new JLabel(playerOne + "'s turn.");
        status = new JLabel(playerTwo + "'s turn.");
        status.setBounds(100, 30, 400, 30);
        contentPane.add(status);

        // This creates the grid of buttons using a nested for loop
        grid = new JButton[columns][rows];

        int counter = 1;
        for (int y = 0; y < rows; y++)
        {
            for (int x = 0; x < columns; x++)
            {
                grid[x][y] = new Tile("", x, y);
                grid[x][y].setBounds(100 + (x * size), 100 + (y * size), size, size);
                grid[x][y].setBackground(Color.WHITE);
                grid[x][y].addActionListener(this);
                contentPane.add(grid[x][y]);
            }
        }
    }

    /** This method is for resetting, it will clear the board back to the color white */

    private void resetGame()
    {
        for(int x = 0; x < columns; x++)
        {
            for(int y = 0; y < rows; y++)
            {
                grid[x][y].setBackground(Color.WHITE);
            }
        }
    }

    /**
     * Handles what happens when a tile on the Connect Four board is clicked.
     * Implements "gravity" by placing the piece in the lowest available row
     * within the selected column.
     *
     * @param e The ActionEvent triggered when a button is pressed.
     */
    public void actionPerformed(ActionEvent e)
    {
        Tile clicked = (Tile) e.getSource();
        System.out.println(clicked.getPosition());

        //This for loops with if statements drops the pieces to the lowest available spot in the column
        for (int i = rows - 1; i >= 0; i--)
        {
            if (grid[clicked.getColumn()][i].getBackground() == Color.WHITE)
            {
                if (currentPlayer == 1)
                {
                    grid[clicked.getColumn()][i].setBackground(Color.YELLOW);
                    status.setText(playerTwo + "'s turn.");
                    currentPlayer = 2;
                }

                else
                {
                    grid[clicked.getColumn()][i].setBackground(Color.RED);
                    status.setText(playerOne + "'s turn.");
                    currentPlayer = 1;
                }
                break;
            }


        }
        //column 1
        if (grid[0][0].getBackground() == grid[0][1].getBackground() &&
                grid[0][1].getBackground() == grid[0][2].getBackground() &&
                grid[0][2].getBackground() == grid[0][3].getBackground() &&
                grid[0][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[0][1].getBackground() == grid[0][2].getBackground() &&
                grid[0][2].getBackground() == grid[0][3].getBackground() &&
                grid[0][3].getBackground() == grid[0][4].getBackground() &&
                grid[0][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[0][2].getBackground() == grid[0][3].getBackground() &&
                grid[0][3].getBackground() == grid[0][4].getBackground() &&
                grid[0][4].getBackground() == grid[0][5].getBackground() &&
                grid[0][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }




        //column two
        if (grid[1][0].getBackground() == grid[1][1].getBackground() &&
                grid[1][1].getBackground() == grid[1][2].getBackground() &&
                grid[1][2].getBackground() == grid[1][3].getBackground() &&
                grid[1][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[1][1].getBackground() == grid[1][2].getBackground() &&
                grid[1][2].getBackground() == grid[1][3].getBackground() &&
                grid[1][3].getBackground() == grid[1][4].getBackground() &&
                grid[1][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[1][2].getBackground() == grid[1][3].getBackground() &&
                grid[1][3].getBackground() == grid[1][4].getBackground() &&
                grid[1][4].getBackground() == grid[1][5].getBackground() &&
                grid[1][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //column 3
        if (grid[2][0].getBackground() == grid[2][1].getBackground() &&
                grid[2][1].getBackground() == grid[2][2].getBackground() &&
                grid[2][2].getBackground() == grid[2][3].getBackground() &&
                grid[2][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[2][1].getBackground() == grid[2][2].getBackground() &&
                grid[2][2].getBackground() == grid[2][3].getBackground() &&
                grid[2][3].getBackground() == grid[2][4].getBackground() &&
                grid[2][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[2][2].getBackground() == grid[2][3].getBackground() &&
                grid[2][3].getBackground() == grid[2][4].getBackground() &&
                grid[2][4].getBackground() == grid[2][5].getBackground() &&
                grid[2][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //column 4
        if (grid[3][0].getBackground() == grid[3][1].getBackground() &&
                grid[3][1].getBackground() == grid[3][2].getBackground() &&
                grid[3][2].getBackground() == grid[3][3].getBackground() &&
                grid[3][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[3][1].getBackground() == grid[3][2].getBackground() &&
                grid[3][2].getBackground() == grid[3][3].getBackground() &&
                grid[3][3].getBackground() == grid[3][4].getBackground() &&
                grid[3][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[3][2].getBackground() == grid[3][3].getBackground() &&
                grid[3][3].getBackground() == grid[3][4].getBackground() &&
                grid[3][4].getBackground() == grid[3][5].getBackground() &&
                grid[3][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //column 5
        if (grid[4][0].getBackground() == grid[4][1].getBackground() &&
                grid[4][1].getBackground() == grid[4][2].getBackground() &&
                grid[4][2].getBackground() == grid[4][3].getBackground() &&
                grid[4][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[4][1].getBackground() == grid[4][2].getBackground() &&
                grid[4][2].getBackground() == grid[4][3].getBackground() &&
                grid[4][3].getBackground() == grid[4][4].getBackground() &&
                grid[4][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[4][2].getBackground() == grid[4][3].getBackground() &&
                grid[4][3].getBackground() == grid[4][4].getBackground() &&
                grid[4][4].getBackground() == grid[4][5].getBackground() &&
                grid[4][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations  " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //column 5
        if (grid[4][0].getBackground() == grid[4][1].getBackground() &&
                grid[4][1].getBackground() == grid[4][2].getBackground() &&
                grid[4][2].getBackground() == grid[4][3].getBackground() &&
                grid[4][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[4][1].getBackground() == grid[4][2].getBackground() &&
                grid[4][2].getBackground() == grid[4][3].getBackground() &&
                grid[4][3].getBackground() == grid[4][4].getBackground() &&
                grid[4][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[4][2].getBackground() == grid[4][3].getBackground() &&
                grid[4][3].getBackground() == grid[4][4].getBackground() &&
                grid[4][4].getBackground() == grid[4][5].getBackground() &&
                grid[4][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //column 6
        if (grid[5][0].getBackground() == grid[5][1].getBackground() &&
                grid[5][1].getBackground() == grid[5][2].getBackground() &&
                grid[5][2].getBackground() == grid[5][3].getBackground() &&
                grid[5][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[5][1].getBackground() == grid[5][2].getBackground() &&
                grid[5][2].getBackground() == grid[5][3].getBackground() &&
                grid[5][3].getBackground() == grid[5][4].getBackground() &&
                grid[5][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[5][2].getBackground() == grid[5][3].getBackground() &&
                grid[5][3].getBackground() == grid[5][4].getBackground() &&
                grid[5][4].getBackground() == grid[5][5].getBackground() &&
                grid[5][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //row 1
        if (grid[0][5].getBackground() == grid[1][5].getBackground() &&
                grid[1][5].getBackground() == grid[2][5].getBackground() &&
                grid[2][5].getBackground() == grid[3][5].getBackground() &&
                grid[0][5].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[1][5].getBackground() == grid[2][5].getBackground() &&
                grid[2][5].getBackground() == grid[3][5].getBackground() &&
                grid[3][5].getBackground() == grid[4][5].getBackground() &&
                grid[1][5].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[2][5].getBackground() == grid[3][5].getBackground() &&
                grid[3][5].getBackground() == grid[4][5].getBackground() &&
                grid[4][5].getBackground() == grid[5][5].getBackground() &&
                grid[2][5].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[3][5].getBackground() == grid[4][5].getBackground() &&
                grid[4][5].getBackground() == grid[5][5].getBackground() &&
                grid[5][5].getBackground() == grid[6][5].getBackground() &&
                grid[3][5].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //row 1
        if (grid[0][4].getBackground() == grid[1][4].getBackground() &&
                grid[1][4].getBackground() == grid[2][4].getBackground() &&
                grid[2][4].getBackground() == grid[3][4].getBackground() &&
                grid[0][4].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[1][4].getBackground() == grid[2][4].getBackground() &&
                grid[2][4].getBackground() == grid[3][4].getBackground() &&
                grid[3][4].getBackground() == grid[4][4].getBackground() &&
                grid[1][4].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[2][4].getBackground() == grid[3][4].getBackground() &&
                grid[3][4].getBackground() == grid[4][4].getBackground() &&
                grid[4][4].getBackground() == grid[5][4].getBackground() &&
                grid[2][4].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[3][4].getBackground() == grid[4][4].getBackground() &&
                grid[4][4].getBackground() == grid[5][4].getBackground() &&
                grid[5][4].getBackground() == grid[6][4].getBackground() &&
                grid[3][4].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //row 3
        if (grid[0][3].getBackground() == grid[1][3].getBackground() &&
                grid[1][3].getBackground() == grid[2][3].getBackground() &&
                grid[2][3].getBackground() == grid[3][3].getBackground() &&
                grid[0][3].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[1][3].getBackground() == grid[2][3].getBackground() &&
                grid[2][3].getBackground() == grid[3][3].getBackground() &&
                grid[3][3].getBackground() == grid[4][3].getBackground() &&
                grid[1][3].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[2][3].getBackground() == grid[3][3].getBackground() &&
                grid[3][3].getBackground() == grid[4][3].getBackground() &&
                grid[4][3].getBackground() == grid[5][3].getBackground() &&
                grid[2][3].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[3][3].getBackground() == grid[4][3].getBackground() &&
                grid[4][3].getBackground() == grid[5][3].getBackground() &&
                grid[5][3].getBackground() == grid[6][3].getBackground() &&
                grid[3][3].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //row 4
        if (grid[0][2].getBackground() == grid[1][2].getBackground() &&
                grid[1][2].getBackground() == grid[2][2].getBackground() &&
                grid[2][2].getBackground() == grid[3][2].getBackground() &&
                grid[0][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[1][2].getBackground() == grid[2][2].getBackground() &&
                grid[2][2].getBackground() == grid[3][2].getBackground() &&
                grid[3][2].getBackground() == grid[4][2].getBackground() &&
                grid[1][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[2][2].getBackground() == grid[3][2].getBackground() &&
                grid[3][2].getBackground() == grid[4][2].getBackground() &&
                grid[4][2].getBackground() == grid[5][2].getBackground() &&
                grid[2][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[3][2].getBackground() == grid[4][2].getBackground() &&
                grid[4][2].getBackground() == grid[5][2].getBackground() &&
                grid[5][2].getBackground() == grid[6][2].getBackground() &&
                grid[3][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //row 5
        if (grid[0][1].getBackground() == grid[1][1].getBackground() &&
                grid[1][1].getBackground() == grid[2][1].getBackground() &&
                grid[2][1].getBackground() == grid[3][1].getBackground() &&
                grid[0][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[1][1].getBackground() == grid[2][1].getBackground() &&
                grid[2][1].getBackground() == grid[3][1].getBackground() &&
                grid[3][1].getBackground() == grid[4][1].getBackground() &&
                grid[1][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[2][1].getBackground() == grid[3][1].getBackground() &&
                grid[3][1].getBackground() == grid[4][1].getBackground() &&
                grid[4][1].getBackground() == grid[5][1].getBackground() &&
                grid[2][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[3][1].getBackground() == grid[4][1].getBackground() &&
                grid[4][1].getBackground() == grid[5][1].getBackground() &&
                grid[5][1].getBackground() == grid[6][1].getBackground() &&
                grid[3][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //row 6
        if (grid[0][0].getBackground() == grid[1][0].getBackground() &&
                grid[1][0].getBackground() == grid[2][0].getBackground() &&
                grid[2][0].getBackground() == grid[3][0].getBackground() &&
                grid[0][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[1][0].getBackground() == grid[2][0].getBackground() &&
                grid[2][0].getBackground() == grid[3][0].getBackground() &&
                grid[3][0].getBackground() == grid[4][0].getBackground() &&
                grid[1][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();


            }
        }
        if (grid[2][0].getBackground() == grid[3][0].getBackground() &&
                grid[3][0].getBackground() == grid[4][0].getBackground() &&
                grid[4][0].getBackground() == grid[5][0].getBackground() &&
                grid[2][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[3][0].getBackground() == grid[4][0].getBackground() &&
                grid[4][0].getBackground() == grid[5][0].getBackground() &&
                grid[5][0].getBackground() == grid[6][0].getBackground() &&
                grid[3][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        // ===== Diagonals ↘ (down-right) =====
        if (grid[0][0].getBackground() == grid[1][1].getBackground() &&
                grid[1][1].getBackground() == grid[2][2].getBackground() &&
                grid[2][2].getBackground() == grid[3][3].getBackground() &&
                grid[0][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }

        if (grid[0][1].getBackground() == grid[1][2].getBackground() &&
                grid[1][2].getBackground() == grid[2][3].getBackground() &&
                grid[2][3].getBackground() == grid[3][4].getBackground() &&
                grid[0][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {

                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");

            }
        }

        if (grid[0][2].getBackground() == grid[1][3].getBackground() &&
                grid[1][3].getBackground() == grid[2][4].getBackground() &&
                grid[2][4].getBackground() == grid[3][5].getBackground() &&
                grid[0][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }

        if (grid[1][0].getBackground() == grid[2][1].getBackground() &&
                grid[2][1].getBackground() == grid[3][2].getBackground() &&
                grid[3][2].getBackground() == grid[4][3].getBackground() &&
                grid[1][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }

        if (grid[1][1].getBackground() == grid[2][2].getBackground() &&
                grid[2][2].getBackground() == grid[3][3].getBackground() &&
                grid[3][3].getBackground() == grid[4][4].getBackground() &&
                grid[1][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }

        if (grid[1][2].getBackground() == grid[2][3].getBackground() &&
                grid[2][3].getBackground() == grid[3][4].getBackground() &&
                grid[3][4].getBackground() == grid[4][5].getBackground() &&
                grid[1][2].getBackground() != Color.WHITE) {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }

        if (grid[2][0].getBackground() == grid[3][1].getBackground() &&
                grid[3][1].getBackground() == grid[4][2].getBackground() &&
                grid[4][2].getBackground() == grid[5][3].getBackground() &&
                grid[2][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }

        if (grid[2][1].getBackground() == grid[3][2].getBackground() &&
                grid[3][2].getBackground() == grid[4][3].getBackground() &&
                grid[4][3].getBackground() == grid[5][4].getBackground() &&
                grid[2][1].getBackground() != Color.WHITE)

        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }

        if (grid[2][2].getBackground() == grid[3][3].getBackground() &&
                grid[3][3].getBackground() == grid[4][4].getBackground() &&
                grid[4][4].getBackground() == grid[5][5].getBackground() &&
                grid[2][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }

        if (grid[3][0].getBackground() == grid[4][1].getBackground() &&
                grid[4][1].getBackground() == grid[5][2].getBackground() &&
                grid[5][2].getBackground() == grid[6][3].getBackground() &&
                grid[3][0].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }

        if (grid[3][1].getBackground() == grid[4][2].getBackground() &&
                grid[4][2].getBackground() == grid[5][3].getBackground() &&
                grid[5][3].getBackground() == grid[6][4].getBackground() &&
                grid[3][1].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }

        if (grid[3][2].getBackground() == grid[4][3].getBackground() &&
                grid[4][3].getBackground() == grid[5][4].getBackground() &&
                grid[5][4].getBackground() == grid[6][5].getBackground() &&
                grid[3][2].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        //diagonal up-right
        if (grid[0][3].getBackground() == grid[1][2].getBackground() &&
                grid[1][2].getBackground() == grid[2][1].getBackground() &&
                grid[2][1].getBackground() == grid[3][0].getBackground() &&
                grid[0][3].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[0][4].getBackground() == grid[1][3].getBackground() &&
                grid[1][3].getBackground() == grid[2][2].getBackground() &&
                grid[2][2].getBackground() == grid[3][1].getBackground() &&
                grid[0][4].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[0][5].getBackground() == grid[1][4].getBackground() &&
                grid[1][4].getBackground() == grid[2][3].getBackground() &&
                grid[2][3].getBackground() == grid[3][2].getBackground() &&
                grid[0][5].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[1][3].getBackground() == grid[2][2].getBackground() &&
                grid[2][2].getBackground() == grid[3][1].getBackground() &&
                grid[3][1].getBackground() == grid[4][0].getBackground() &&
                grid[1][3].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[1][4].getBackground() == grid[2][3].getBackground() &&
                grid[2][3].getBackground() == grid[3][2].getBackground() &&
                grid[3][2].getBackground() == grid[4][1].getBackground() &&
                grid[1][4].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[1][5].getBackground() == grid[2][4].getBackground() &&
                grid[2][4].getBackground() == grid[3][3].getBackground() &&
                grid[3][3].getBackground() == grid[4][2].getBackground() &&
                grid[1][5].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[2][3].getBackground() == grid[3][2].getBackground() &&
                grid[3][2].getBackground() == grid[4][1].getBackground() &&
                grid[4][1].getBackground() == grid[5][0].getBackground() &&
                grid[2][3].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[2][4].getBackground() == grid[3][3].getBackground() &&
                grid[3][3].getBackground() == grid[4][2].getBackground() &&
                grid[4][2].getBackground() == grid[5][1].getBackground() &&
                grid[2][4].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[2][5].getBackground() == grid[3][4].getBackground() &&
                grid[3][4].getBackground() == grid[4][3].getBackground() &&
                grid[4][3].getBackground() == grid[5][2].getBackground() &&
                grid[2][5].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[3][3].getBackground() == grid[4][2].getBackground() &&
                grid[4][2].getBackground() == grid[5][1].getBackground() &&
                grid[5][1].getBackground() == grid[6][0].getBackground() &&
                grid[3][3].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[3][4].getBackground() == grid[4][3].getBackground() &&
                grid[4][3].getBackground() == grid[5][2].getBackground() &&
                grid[5][2].getBackground() == grid[6][1].getBackground() &&
                grid[3][4].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }
        if (grid[3][5].getBackground() == grid[4][4].getBackground() &&
                grid[4][4].getBackground() == grid[5][3].getBackground() &&
                grid[5][3].getBackground() == grid[6][2].getBackground() &&
                grid[3][5].getBackground() != Color.WHITE)
        {
            if (currentPlayer == 1)
            {
                status.setText("Congratulations " + playerOne + ", you won!!!");
                resetGame();
            }
            else
            {
                status.setText("Congratulations " + playerTwo + ", you won!!!");
                resetGame();
            }
        }



        for (int x = 0; x < columns && boardFull; x++)
        {
            for (int y = 0; y < rows; y++)
            {
                boardFull = false;
                break;
            }
        }
        if (boardFull)
        {
            status.setText("It's a draw");
            resetGame();
        }


    }

    /**
     * This is the main method; it takes one parameter.
     *
     * @param args This is a string array variable.
     */
    public static void main (String args [])
    {
        ConnectFour frame = new ConnectFour();
        frame.setVisible(true);
    }
}
import javax.swing.*;

    /**
     * The Tile class represents a single button in the Connect Four game grid.
     * Each tile stores its row and column position within the board.
    */
public class Tile extends JButton
{
    /** This is an integer that represents the column index of this tile in the game grid */
    private int column;

    /** This is an integer that represents the Row index of this tile in the game grid */
    private int row;

    /**
     * Constructor: creates a tile (button) with a label (s)
     * and stores its position using x (column) and y (row).
     *
     * @param s This is String
     * @param x This is an integer
     * @param y This is an integer
     */
    public Tile (String s, int x, int y)
    {
        // Calls JButton constructor to set the button text
        super(s);

        // Store column index
        column =x;

        // Store row index
        row = y;
    }

    /**
     * Returns the position of the tile as a string.
     * Example output: (2, 3)
     *
     * @return Returns a String that the position you click on the JButton on the Connect Four grid
     */
    public String getPosition()
    {
        return "(" + column + "0" + ", " + row + ")";
    }

    /**
     *
     *
     * @return Returns an integer/position of the column you clicked on a JButton of the Connect Four grid
     */
    public int getColumn()
    {
        return column;
    }

    /**
     *
     *
     * @return Returns an integer/position of the row you clicked on a JButton of the Connect Four grid
     */
    public int getRow()
    {
        return row;
    }
}

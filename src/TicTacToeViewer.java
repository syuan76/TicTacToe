import javax.swing.*;
import java.awt.*;

public class TicTacToeViewer extends JFrame {
    // TODO: Complete this class
    private Square[][] board;
    private final int WINDOW_WIDTH = 500;
    private final int WINDOW_HEIGHT = 500;
    private final int TITLE_BAR_HEIGHT = 23;

    private TicTacToe backend;
    private Image[] markerImages;

    public TicTacToeViewer(TicTacToe backend) {
        this.backend = backend;

        markerImages = new Image[2];
        markerImages[0] = new ImageIcon("resources/X.png").getImage();
        markerImages[1] = new ImageIcon("resources/O.png").getImage();

        board = backend.getBoard();

        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setTitle("Tic Tac Toe");
        this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        this.setVisible(true);
    }

    public Image[] getImages() {
        return markerImages;
    }

    public void paint(Graphics g) {
        g.setColor(Color.white);
        g.fillRect(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);

        g.setColor(Color.red);
        g.setFont(new Font("SansSerif", Font.BOLD, 18));

        // Top labels
        for (int i = 0; i < 3; i++) {
            g.drawString("" + i, 100 + i * 100 + 100 / 2 - 5, 85);
        }
        // Left labels
        for (int i = 0; i < 3; i++) {
            g.drawString("" + i, 75, 100 + i * 100 + 100 / 2);
        }

        g.setColor(Color.black);
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] != null) {
                    board[i][j].draw(g);
                }
            }
        }

        if (backend.getGameOver()) {
            g.setColor(Color.black);
            g.setFont(new Font("SansSerif", Font.BOLD, 35));
            if (backend.checkTie()) {
                g.drawString("It's a Tie!", 175, 450);
            } else {
                g.drawString(backend.getWinner() + " Wins!", 200, 450);
            }
        }
    }
}

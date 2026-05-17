import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PingPong extends JPanel implements ActionListener, KeyListener {

    int ballX = 250, ballY = 200, ballSpeedX = 3, ballSpeedY = 3;
    int paddle1Y = 150, paddle2Y = 150;
    int score1 = 0, score2 = 0;
    Timer timer;

    public PingPong() {
        timer = new Timer(10, this);
        timer.start();
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
    }


    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);

        g.fillRect(10, paddle1Y, 10, 100);      // P p
        g.fillRect(470, paddle2Y, 10, 100);    // AI p
        g.fillOval(ballX, ballY, 20, 20);      // Ball

        g.drawString("Farhan: " + score1, 50, 20);
        g.drawString("AI: " + score2, 400, 20);
    }

    public void actionPerformed(ActionEvent e) {

        ballX += ballSpeedX;
        ballY += ballSpeedY;

        // ai

        if (ballY > paddle2Y + 50) paddle2Y += 3;
        if (ballY < paddle2Y + 50) paddle2Y -= 3;

        // Ball wall collision
        if (ballY <= 0 || ballY >= getHeight() - 20) {
            ballSpeedY = -ballSpeedY;
        }

        // Paddle collision
        if (ballX <= 20 && ballY >= paddle1Y && ballY <= paddle1Y + 100) {
            ballSpeedX = -ballSpeedX;
        }

        if (ballX >= 460 && ballY >= paddle2Y && ballY <= paddle2Y + 100) {
            ballSpeedX = -ballSpeedX;
        }

        // Scoring
        if (ballX < 0) {
            score2++;
            resetBall();
        }

        if (ballX > getWidth()) {
            score1++;
            resetBall();
        }

        repaint();
    }

    void resetBall() {
        ballX = 250;
        ballY = 200;
        ballSpeedX = -ballSpeedX;
    }

    // Keyboard (only player)
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_W) paddle1Y -= 20;
        if (e.getKeyCode() == KeyEvent.VK_S) paddle1Y += 20;
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ping Pong game");
        PingPong game = new PingPong();
        frame.add(game);
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

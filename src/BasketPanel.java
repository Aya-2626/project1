import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class BasketPanel extends JPanel implements KeyListener {

    private Ball ball;
    //get+set
    public Ball getBall() {
        return ball;
    }
    public void setBall(Ball ball) {this.ball = ball;}


    public BasketPanel(Ball ball) {
        this.ball = ball;
        setFocusable(true);
        requestFocusInWindow();
        addKeyListener(this);

    }

    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> ball.moveLeft();
            case KeyEvent.VK_RIGHT -> ball.moveRight();
            case KeyEvent.VK_UP -> ball.moveUp();
            case KeyEvent.VK_DOWN -> ball.moveDown();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) { }

    @Override
    public void keyTyped(KeyEvent e) { }




  //  @Override
  public void paintComponent(Graphics g) {
        //לצייר הסל
        super.paintComponent(g);
        int diameter = 100;
        int x = (getWidth() - diameter) / 2;
        int y = getHeight() - diameter - 20;
        g.setColor(Color.ORANGE);
        for (int i = 0; i < 10; i++) {  // ככל שהמספר גדול יותר, הקו נראה עבה יותר
            g.drawOval(x - i, y - i, diameter + 2 * i, diameter + 2 * i);
        }
        // ציור הכדור
        if (ball != null) {
            ball.paint(g);
        }
    }


 }
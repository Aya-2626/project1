import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Random;

import static jdk.jfr.internal.consumer.EventLog.start;
import static jdk.jfr.internal.consumer.EventLog.stop;

public class GameWindow extends JFrame {

    public static final int WINDOW_WIDTH= 800;
    public static final int WINDOW_HEIGHT= 600;
    private Ball ball;
    private BasketPanel basketPanel;
    private int score = 0;   // מונה נקודות
    private JLabel scoreLabel ;
    private JButton restartBtn;
    private Random random = new Random();



    public GameWindow() {
        setTitle("Basketball Game");
        setSize(WINDOW_WIDTH,WINDOW_HEIGHT);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        ball=new Ball(random.nextInt(WINDOW_WIDTH - Ball.SIZE) , 0);
        basketPanel = new BasketPanel(ball);
        add(basketPanel, BorderLayout.CENTER);

        // לייבל לניקוד
        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(scoreLabel, BorderLayout.NORTH);

        // כפתורי שליטה
        JPanel buttonsPanel = new JPanel();
        JButton startBtn = new JButton("Start");
        JButton stopBtn = new JButton("Stop");
        restartBtn = new JButton("Restart");

        buttonsPanel.add(startBtn);
        buttonsPanel.add(stopBtn);
        buttonsPanel.add(restartBtn);
        add(buttonsPanel, BorderLayout.SOUTH);

       new Thread(()->{
            while (true){
                ball.fall();
                checkScore();       // בדיקה אם נכנס לסל
                basketPanel.repaint();
                try {
                    Thread.sleep(20);
                }catch (InterruptedException e){
                }
            }
        }).start();


        startBtn.addActionListener(e ->{
                        ball.start();
                basketPanel.requestFocusInWindow();  });
        stopBtn.addActionListener(e ->{
            ball.stop();
            basketPanel.requestFocusInWindow();
        });
        restartBtn.addActionListener(e -> {
            restartGame();
            basketPanel.requestFocusInWindow();
        });
        setVisible(true);
    }

    private void checkScore() {
        // מיקום החישוק
        int hoopDiameter = 100;
        int hoopX = (basketPanel.getWidth() - hoopDiameter) / 2;
        int hoopY = basketPanel.getHeight() - hoopDiameter - 20;

        Rectangle hoopBounds = new Rectangle(hoopX, hoopY, hoopDiameter, hoopDiameter);
        Rectangle ballBounds = new Rectangle(ball.getX(), ball.getY(), Ball.SIZE, Ball.SIZE);

        // אם הכדור חצה את החישוק מלמעלה
        if (hoopBounds.intersects(ballBounds) && ball.getY() < hoopY) {
            score++;
            scoreLabel.setText("Score: " + score);

        // איפוס מיקום רנדומלי מלמעלה
        ball.setX(random.nextInt(WINDOW_WIDTH - Ball.SIZE));
        ball.setY(20);
        }

    // אם הכדור נפל למטה בלי להיכנס
    if (ball.getY() > basketPanel.getHeight()) {
        ball.setX(random.nextInt(WINDOW_WIDTH - Ball.SIZE));
        ball.setY(20);
    }
    }

    private void restartGame() {
        // לא מאפסים את score
        ball.setX(random.nextInt(WINDOW_WIDTH - Ball.SIZE));
        ball.setY(20);
        basketPanel.repaint();
    }
}
import javax.swing.*;
import java.awt.*;


public class Main {
    public static final int WINDOW_WIDTH= 800;
    public static final int WINDOW_HEIGHT= 600;

    public static void main(String[] args) {
        //שותפים :איה אבו רביעה ,ת.ז_215103672
        //משחק קדורסל ,חלון ראשון הוא הוראות לשחקן ויש כפתור התחלת המשחק שמעביר לחלון אחר ,וכפתור יציאה סוגר החלון .
        // חלון שני המשחק עם שלושת כפתורים התחל לזרוק הכדור לסל וכפתור הפסק ,וכפתור שחק שוב ונספר מספר הכנסות הכדור לסל ומוצג לשחקן

         // יצירת חלון הוראות
        JFrame instructionsWindow = new JFrame("Basketball Game - Instructions");
        instructionsWindow.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        instructionsWindow.setLocationRelativeTo(null);
        instructionsWindow.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        instructionsWindow.setResizable(false);
        instructionsWindow.setLayout(null);

        // הגדרת גופנים
        Font font1 = new Font("Arial", Font.BOLD | Font.ITALIC, 26);
        Font font2 = new Font("Arial", Font.PLAIN, 20);

        // כותרת
        JLabel labelTitle = new JLabel("Welcome To Basketball Game :)");
        labelTitle.setBounds(150, 20, 600, 40);
        labelTitle.setFont(font1);
        labelTitle.setForeground(Color.BLUE);
        instructionsWindow.add(labelTitle);

        // הוראות
        JLabel instr1 = new JLabel("1. You have to put the ball into the basket");
        instr1.setBounds(100, 100, 600, 30);
        instr1.setFont(font2);

        JLabel instr2 = new JLabel("2. When you enter the ball you will collect points");
        instr2.setBounds(100, 140, 600, 30);
        instr2.setFont(font2);

        JLabel instr3 = new JLabel("provided that the ball enters from the top ");
        instr3.setBounds(100, 180, 600, 30);
        instr3.setFont(font2);

        JLabel instr4 = new JLabel("of the basket and not from the sides");
        instr4.setBounds(100, 220, 600, 30);
        instr4.setFont(font2);

        JLabel instr5 = new JLabel("3. You can pause the game or try again");
        instr5.setBounds(100, 260, 600, 30);
        instr5.setFont(font2);

        JLabel instr6 = new JLabel(" Have fun and good luck!");
        instr6.setBounds(100, 300, 600, 30);
        instr6.setFont(font2);

        instructionsWindow.add(instr1);
        instructionsWindow.add(instr2);
        instructionsWindow.add(instr3);
        instructionsWindow.add(instr4);
        instructionsWindow.add(instr5);
        instructionsWindow.add(instr6);

        // כפתור START
        JButton startBtn = new JButton("START");
        startBtn.setBounds(300, 350, 200, 50);
        startBtn.setFont(new Font("Tahoma", Font.BOLD, 24));
        startBtn.setBackground(Color.GRAY);

        startBtn.addActionListener(e -> {
            instructionsWindow.dispose(); // סגירת חלון הוראות
            GameWindow gw = new GameWindow(); // פתיחת המשחק
            gw.setVisible(true);
        });

        instructionsWindow.add(startBtn);

        // כפתור EXIT
        JButton exitBtn = new JButton("EXIT");
        exitBtn.setBounds(300, 420, 200, 50);
        exitBtn.setFont(new Font("Tahoma", Font.BOLD, 20));
        exitBtn.setBackground(Color.RED);
        exitBtn.setForeground(Color.WHITE);

        exitBtn.addActionListener(e -> System.exit(0));
        instructionsWindow.add(exitBtn);

        // הצגת החלון
        instructionsWindow.setVisible(true);
    }


}
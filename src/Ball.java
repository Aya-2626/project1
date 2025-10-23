import java.awt.*;
import java.util.Random;


public class Ball {
        public static final int SIZE = 30;
        private int x, y;
        private boolean moving = true; // האם הכדור זז

        public void moveRight(){
            this.x++;
        }
         public void moveLeft(){
            this.x--;
         }
         public void moveUp(){
           this.y--;
         }
         public void moveDown(){
            this.y++;
         }


      public Ball( int x,int y) {
           this.x=x;
           this.y=y;
        }

        public void fall() {
            if (moving){
             this.y++;}
        }

        public void stop() {
        moving = false; // עוצר את הכדור
        }

        public void start() {
        moving = true; // מחזיר לתנועה
        }

        public void paint(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillOval(this.x, this.y,SIZE,SIZE);
        }

        // גטרים וסטרים
        public int getX() { return x; }
        public void setX(int x) { this.x = x; }
        public int getY() { return y; }
        public void setY(int y) { this.y = y; }
    }


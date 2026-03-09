import java.awt.*;

public class Alien {    //all my variables are listed here
    String name;
    Image aliveImage;
    Image deadImage;
    int xpos;
    int ypos;
    double dx;
    double dy;
    int width;
    int height;
    Rectangle hitbox;
    boolean isAlive = true;
    int time=0;
    boolean hasHit=false;
    boolean up =false;
    boolean down = false;
    boolean left = false;
    boolean right = false;
    int health;

    public Alien(int xposInput, int yposInput, double dxInput,
                 double dyInput, int widthInput, int heightInput, int healthInput) { //creates the character
        xpos = xposInput;
        ypos = yposInput;
        dx = dxInput;
        dy = dyInput;
        width = widthInput;
        height = heightInput;
        health = healthInput;

        hitbox = new Rectangle(xpos, ypos, width, height);

    }

    public void disappear(){        //makes a way for my character to die
        if(isAlive == false){
            width = 0;
            height = 0;
        }
    }

    public void move() {   //moves my character and keeps it on the screen
        //xpos = xpos+(int)dx;
        //ypos = ypos+(int)dy;
        if (up) {
            ypos = ypos - (int) dy;
        }
        if (down) {
            ypos = ypos + (int) dy;
        }
        if (right) {
            xpos = xpos + (int) dx;
        }
        if (left) {
            xpos = xpos - (int) dy;
        }
        if (xpos >= 900) {
            xpos = 1;
        }
        if (xpos <= 0) {
            xpos = 899;
        }
        if (ypos >= 700) {
            ypos = 1;
        }
        if (ypos <= 0) {
            ypos = 699;
        }
        hitbox = new Rectangle(xpos, ypos, width, height);

    }

    public static void main(String[] args) {

    }
}

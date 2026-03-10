import java.awt.*;

public class OctopusAlien { //all my variables are listed here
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
    boolean isAlive = false;
    int time=0;
    boolean hasHit=false;
    boolean up =false;
    boolean down = false;
    boolean left = false;
    boolean right = false;
    int health;

    public OctopusAlien(int xposInput, int yposInput, double dxInput,
                        double dyInput, int widthInput, int heightInput, int healthInput) {//creates the character
        xpos = xposInput;
        ypos = yposInput;
        dx = dxInput;
        dy = dyInput;
        health = healthInput;
        if(isAlive = false){//makes a way for my character to die
            width = 0;
            height = 0;
        }
        else{
            width = widthInput;
            height = heightInput;
        }

        hitbox = new Rectangle(xpos, ypos, width, height);

    }


    public void move(){//moves my character and keeps it on the screen
        xpos = xpos+(int)dx;
        ypos = ypos+(int)dy;
        if(xpos>=900){
            xpos = 1;
        }
        if(xpos<=0){
            xpos =899;
        }
        if(ypos>=600){
            ypos=1;
        }
        if(ypos <=0){
            ypos=599;
        }
        hitbox = new Rectangle(xpos, ypos, width, height);
    }



}


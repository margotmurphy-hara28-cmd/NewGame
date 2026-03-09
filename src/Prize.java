import java.awt .*;

    public class Prize {    //all my variables are listed here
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
        int time = 0;
        boolean hasHit = false;
        boolean up = false;
        boolean down = false;
        boolean left = false;
        boolean right = false;
        int health;

        public Prize(int xposInput, int yposInput, double dxInput,
                            double dyInput, int widthInput, int heightInput, int healthInput) {//creates the character
            xpos = xposInput;
            ypos = yposInput;
            dx = dxInput;
            dy = dyInput;
            health = healthInput;
            if (isAlive = false) {//makes a way for my character to die
                width = 0;
                height = 0;
            } else {
                width = widthInput;
                height = heightInput;
            }

            hitbox = new Rectangle(xpos, ypos, width, height);

        }

    }
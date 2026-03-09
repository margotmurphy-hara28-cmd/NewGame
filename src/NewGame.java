import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferStrategy;
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
public class NewGame implements Runnable, KeyListener, MouseListener {

    //Sets the width and height of the program window! This makes creating backgrounds easier.
    final int WIDTH = 1000;
    final int HEIGHT = 700;
//Array == make an array of planets
    //make a YOU WIN picture with the instructions to press a key in order


    //these are the images that show up, both characters and backgrounds, defines them
    Image background;
    Image backgroundPlanet1;
    Image backgroundWinScreen;
    Image backgroundPlanet2;
    Alien alien;
    Planet Saturn;
    Planet Jupiter;
    int stage = 0;
    octopusAlien[] octopus1;
    octopusAlien octopus2;
    Prize orangeFlower1;
    nextStep star;



    public NewGame() { // NewGame constructor
        setUpGraphics();
        //This section creates the characters necessary for the game
        background = Toolkit.getDefaultToolkit().getImage("space.jpg");
        backgroundPlanet1 = Toolkit.getDefaultToolkit().getImage("saturn place.jpg");
        backgroundPlanet2= Toolkit.getDefaultToolkit().getImage("jupiter place.jpg");
        alien = new Alien(400,400,4,4,60,40,20);
        alien.aliveImage = Toolkit.getDefaultToolkit().getImage("ufo.png");
        Saturn = new Planet(200,400,4,4,100,100,40);
        Saturn.aliveImage = Toolkit.getDefaultToolkit().getImage("saturn.png");
        Jupiter = new Planet(600,300,0,0,100,100,40);
        Jupiter.aliveImage = Toolkit.getDefaultToolkit().getImage("Jupiter.png");
        octopus1= new octopusAlien[5];
        for (int i = 0; i < octopus1.length; i++) {
            octopus1[i] = new octopusAlien(200+(4*i),200+(4*i),3+i,2+i,50,50,40);
            octopus1[i].aliveImage = Toolkit.getDefaultToolkit().getImage("octopus.png");
            octopus1[i].isAlive = false;
        }
        octopus2 = new octopusAlien(500,700,2,6,50,50,40);
        octopus2.aliveImage = Toolkit.getDefaultToolkit().getImage("octopus.png");
        octopus2.isAlive = false;
        orangeFlower1 = new Prize(600,600,0,0,30,30,20);
        orangeFlower1.isAlive = false;
        orangeFlower1.aliveImage= Toolkit.getDefaultToolkit().getImage("orange flower.png");
        backgroundWinScreen = Toolkit.getDefaultToolkit().getImage("better win screen.png");
        star = new nextStep(500,500,0,0,50,50,20);
        star.aliveImage = Toolkit.getDefaultToolkit().getImage("star.png");
        //places the characters on the screen at certain coordinates, decides the speed at which they move and their sizes

    }

    public void moveThings() {
        //This lets my characters move, accessing the code from the class
        alien.move();
        alien.disappear();
        for (int i = 0; i < octopus1.length; i++) {
            octopus1[i].move();
        }
        octopus2.move();
    }

    public void checkCollision(){ // what happens when the octopus and alien collide
        for (int i = 0; i < octopus1.length; i++) {
            if(octopus1[i].hitbox.intersects(alien.hitbox) && octopus1[i].isAlive){
                System.out.println("crash");
                stage=0;
            }
            else if(alien.hitbox.intersects(orangeFlower1.hitbox) && orangeFlower1.isAlive){
                orangeFlower1.isAlive = false;
                orangeFlower1.width = 0;
                orangeFlower1.height = 0;
                stage = 2;
            }
        }
    }


    public void endGame(){  //tbd

    }



    private void render() {
        //draws my characters
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);
        if (stage == 0) {
            for (int i = 0; i < octopus1.length; i++) {
                octopus1[i].isAlive = false;
            }
            octopus2.isAlive = false;
            Saturn.isAlive = true;
            g.drawImage(background, 0, 0, WIDTH, HEIGHT, null);
            g.drawImage(Saturn.aliveImage,Saturn.xpos,Saturn.ypos,Saturn.width,Saturn.height,null);
            g.drawImage(alien.aliveImage,alien.xpos,alien.ypos,alien.width,alien.height,null);
            g.drawImage(Jupiter.aliveImage,Jupiter.xpos,Jupiter.ypos,Jupiter.width,Jupiter.height,null);

        }
        else if(stage == 1){

            octopus2.isAlive = true;
            g.drawImage(backgroundPlanet1, 0, 0, WIDTH, HEIGHT, null);
            g.drawImage(alien.aliveImage,alien.xpos,alien.ypos,alien.width,alien.height,null);
            g.drawImage(octopus2.aliveImage,octopus2.xpos,octopus2.ypos,octopus2.width,octopus2.height,null);
            Saturn.isAlive = false;
            orangeFlower1.isAlive = true;
            g.drawImage(orangeFlower1.aliveImage,orangeFlower1.xpos,orangeFlower1.ypos,orangeFlower1.width,orangeFlower1.height,null);
            for (int i = 0; i < octopus1.length; i++) {
                octopus1[i].isAlive = true;
                g.drawImage(octopus1[i].aliveImage,octopus1[i].xpos,octopus1[i].ypos,octopus1[i].width,octopus1[i].height,null);
            }

        }
        else if(stage == 2){
            for (int i = 0; i < octopus1.length; i++) {
                octopus1[i].isAlive = false;
            }
            octopus2.isAlive = false;
            star.isAlive = true;
            g.drawImage(backgroundWinScreen, 0, 0, WIDTH, HEIGHT, null);
            g.drawImage(star.aliveImage,star.xpos,star.ypos,star.width,star.height,null);
        }
        else if (stage ==3){
            g.drawImage(backgroundPlanet2, 0, 0, WIDTH, HEIGHT, null);
        }


        // Keep the code below at the end of render()
        g.dispose();
        bufferStrategy.show();
    }


    //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
    //Declare the variables needed for the graphics
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;
    public BufferStrategy bufferStrategy;


    // PSVM: This is the code that runs first and automatically
    public static void main(String[] args) {
        NewGame ex = new NewGame();   //creates a new instance of the game
        new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method
    }

    // main thread
    // this is the code that plays the game after you set things up
    public void run() {
        //for the moment we will loop things forever.
        while (true) {
            moveThings();//move all the game objects
            checkCollision();

            endGame();

            render();  // paint the graphics
            pause(10); // sleep for 10 ms
        }
    }

    //Pauses or sleeps the computer for the amount specified in milliseconds
    public void pause(int time ) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
        }
    }

    private Image getImage(String filename){
        return Toolkit.getDefaultToolkit().getImage(filename);
    }

    //Graphics setup method
    private void setUpGraphics() {
        frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

        panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
        panel.setLayout(null);   //set the layout

        // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
        // and trap input events (Mouse and Keyboard events)
        canvas = new Canvas();
        canvas.setBounds(0, 0, WIDTH, HEIGHT);
        canvas.setIgnoreRepaint(true);

        canvas.addKeyListener(this);
        canvas.addMouseListener(this);
        panel.add(canvas);  // adds the canvas to the panel.

        // frame operations
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
        frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
        frame.setResizable(false);   //makes it so the frame cannot be resized
        frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

        // sets up things so the screen displays images nicely.
        canvas.createBufferStrategy(2);
        bufferStrategy = canvas.getBufferStrategy();
        canvas.requestFocus();
        System.out.println("DONE graphic setup");
    }

    @Override
    public void keyTyped(KeyEvent e) {  // we won't use this

    }

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println(e.getKeyCode()); //allows for using keys to move my characters
        int key = e.getKeyCode();
        if(key == 38){
            alien.up = true;
        }
        else if(key == 39){
            alien.right = true;
        }
        else if(key == 40){
            alien.down = true;
        }
        else if(key == 37){
            alien.left = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println(e.getKeyCode());
        int key = e.getKeyCode();
        if(key == 38){
            alien.up = false;
        }
        else if(key == 39){
            alien.right = false;
        }
        else if(key == 40){
            alien.down = false;
        }
        else if(key == 37){
            alien.left = false;
        }

    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {//lets me use buttons on the screen clicked with the mouse
        System.out.println("Mouse clicked");
        int mouseX = e.getX();
        int mouseY = e.getY();
        if (Saturn.hitbox.contains(mouseX,mouseY)){
            System.out.println("Clicked on Planet");
        }
        else if (star.hitbox.contains(mouseX,mouseY) && star.isAlive == true && stage ==2){
            System.out.println("clicked on star");
        }
        else if (Jupiter.hitbox.contains(mouseX,mouseY) && Jupiter.isAlive == true && stage ==1){
            System.out.println("clicked on Planet!");
        }
        else{
            System.out.println("Misclick");
        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("mouse released!");
        int mouseX = e.getX();
        int mouseY = e.getY();
        if (Saturn.hitbox.contains(mouseX,mouseY)){
            System.out.println("Clicked on Planet");
            stage = 1;
        }
        else if(star.hitbox.contains(mouseX,mouseY) && star.isAlive == true && stage ==2){
            stage = 1;
        }
        else if ( Jupiter.hitbox.contains(mouseX,mouseY) && Jupiter.isAlive == true && stage == 1){
            stage = 3;
        }
        else{
            System.out.println("Misclick");
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
//XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
}

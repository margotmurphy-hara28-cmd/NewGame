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

    //IMPORTANT NOTE: TO MOVE BACK TO THE HOME SCREEN, PRESS THE STAR


    //these are the images that show up, both characters and backgrounds, defines them
    Image background; // creates the background
    Image backgroundPlanet1; // creates the background for when the planet is Saturn
    Image backgroundWinScreen;// creates the success background
    Image backgroundPlanet2; // creates the background for when the planet is Jupiter
    Alien alien; // creates the main character
    Planet saturn; // creates Saturn
    Planet Jupiter; // creates Jupiter
    int stage = 0; // sets the setting to 0, the outer space scene
    OctopusAlien[] octopus1; // creates an array of octopus aliens
    OctopusAlien octopus2; // creates an extra octopus alien
    Prize orangeFlower1; // creates the orange flower
    NextStep star; // creates the star
    JupiterAlien[] jupiter1; // creates the array of Jupiter aliens
    MarsAlien[] mars1; // creates array of Mars aliens
    Prize purpleFlower; // creates the purple flower prize
    Planet Mars; // creates the planet Mars
    Image backgroundPlanet3; // draws the background for Mars
    Image number1; // draws my number 1
    Image number2; // draws my number 2
    Image number3; // draws my number 3
    Prize pinkFlower; // draws the pink flower prize
    Image finalWinScreen; // makes the game-end screen

    public NewGame() { // NewGame constructor
        setUpGraphics();
        //This section creates the characters necessary for the game
        background = Toolkit.getDefaultToolkit().getImage("space.jpg"); // makes the image for the original background
        backgroundPlanet1 = Toolkit.getDefaultToolkit().getImage("saturn place.jpg"); // makes the image for the Saturn background
        backgroundPlanet2= Toolkit.getDefaultToolkit().getImage("jupiter place.jpg"); // makes the image for the Jupiter background
        backgroundPlanet3= Toolkit.getDefaultToolkit().getImage("marssurface.jpg"); // makes the image for the Mars background
        alien = new Alien(400,400,4,4,60,40,20); // creates the alien character!
        alien.aliveImage = Toolkit.getDefaultToolkit().getImage("ufo.png");// creates the alien image
        saturn = new Planet(200,400,4,4,100,100,40); // creates the planet image
        saturn.aliveImage = Toolkit.getDefaultToolkit().getImage("saturn.png"); // creates the image for Saturn
        Jupiter = new Planet(600,300,0,0,100,100,40); // creates Jupiter
        Jupiter.aliveImage = Toolkit.getDefaultToolkit().getImage("Jupiter.png"); // creates the image for Jupiter
        Mars = new Planet(100,100,0,0,100,100,40); // creates the image for Mars
        Mars.aliveImage = Toolkit.getDefaultToolkit().getImage("mars.png"); // creates the image for Mars
        number1 = Toolkit.getDefaultToolkit().getImage("1.png"); //creates the number one image
        number2 = Toolkit.getDefaultToolkit().getImage("2.png");// creates the number two image
        number3 = Toolkit.getDefaultToolkit().getImage("3.png"); // creates the number three image
        octopus1= new OctopusAlien[5]; // creates the octopus alien array
        for (int i = 0; i < octopus1.length; i++) { //creates the octopus array
            octopus1[i] = new OctopusAlien(200+(4*i),200+(4*i),3+i,2+i,50,50,40);
            octopus1[i].aliveImage = Toolkit.getDefaultToolkit().getImage("octopus.png");
            octopus1[i].isAlive = false;
        }
        jupiter1= new JupiterAlien[5]; // creates the Jupiter alien array
        for (int i = 0; i < jupiter1.length; i++) {
            jupiter1[i] = new JupiterAlien(200+(4*i),200+(4*i),3+i,2+i,50,50,40);
            jupiter1[i].aliveImage = Toolkit.getDefaultToolkit().getImage("horse.png");
            jupiter1[i].isAlive = false;
        }
        mars1 = new MarsAlien[5]; // creates the Mars alien array
        for (int i = 0; i < mars1.length; i++) {
            mars1[i] = new MarsAlien(200+(4*i),200+(4*i),3+i,2+i,50,50,40);
            mars1[i].aliveImage = Toolkit.getDefaultToolkit().getImage("redbird.png");
            mars1[i].isAlive = false;
        }
        octopus2 = new OctopusAlien(500,700,2,6,50,50,40);//creates the new alien
        octopus2.aliveImage = Toolkit.getDefaultToolkit().getImage("octopus.png");
        octopus2.isAlive = false;
        orangeFlower1 = new Prize(600,600,0,0,30,30,20);//creates the new flower
        orangeFlower1.isAlive = false;
        orangeFlower1.aliveImage= Toolkit.getDefaultToolkit().getImage("orange flower.png");
        purpleFlower = new Prize(400,600,0,0,30,30,20);//creates the new purple flower
        purpleFlower.isAlive = false;
        purpleFlower.aliveImage= Toolkit.getDefaultToolkit().getImage("purpleflower.png");
        pinkFlower = new Prize(800,100,0,0,30,30,20); // creates the new pink flower
        pinkFlower.isAlive = false;
        pinkFlower.aliveImage= Toolkit.getDefaultToolkit().getImage("pinkflower.png");
        backgroundWinScreen = Toolkit.getDefaultToolkit().getImage("better win screen.png");
        finalWinScreen = Toolkit.getDefaultToolkit().getImage("finalwinscreen.png");
        star = new NextStep(500,500,0,0,50,50,20);//creates the star character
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
        for (int i = 0; i < jupiter1.length; i++) {
            jupiter1[i].move();
        }
        for (int i = 0; i < mars1.length; i++) {
            mars1[i].move();
        }
        octopus2.move();
    }

    public void checkCollision(){ // what happens when various characters collide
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
            else if(jupiter1[i].hitbox.intersects(alien.hitbox) && jupiter1[i].isAlive){
                System.out.println("crash");
                stage=0;
            }
            else if(alien.hitbox.intersects(purpleFlower.hitbox) && purpleFlower.isAlive){
                purpleFlower.isAlive = false;
                purpleFlower.width = 0;
                purpleFlower.height = 0;
                stage = 2;
            }
            else if(mars1[i].hitbox.intersects(alien.hitbox) && mars1[i].isAlive){
                System.out.println("crash");
                stage=0;
            }
            else if(alien.hitbox.intersects(pinkFlower.hitbox) && pinkFlower.isAlive){
                pinkFlower.isAlive = false;
                pinkFlower.width = 0;
                pinkFlower.height = 0;
                stage = 5;
            }
        }
    }





    private void render() {
        //draws my characters, depending on the stage
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);
        if (stage == 0) {
            for (int i = 0; i < octopus1.length; i++) {
                octopus1[i].isAlive = false;
            }
            octopus2.isAlive = false;
            saturn.isAlive = true;
            g.drawImage(background, 0, 0, WIDTH, HEIGHT, null);
            g.drawImage(number1, 200, 400, 30, 30, null);
            g.drawImage(saturn.aliveImage,saturn.xpos,saturn.ypos,saturn.width,saturn.height,null);
            g.drawImage(alien.aliveImage,alien.xpos,alien.ypos,alien.width,alien.height,null);
            g.drawImage(Jupiter.aliveImage,Jupiter.xpos,Jupiter.ypos,Jupiter.width,Jupiter.height,null);
            g.drawImage(number2, 600, 300, 30, 30, null);
            g.drawImage(Mars.aliveImage,Mars.xpos,Mars.ypos,Mars.width,Mars.height,null);
            g.drawImage(number3, 100, 100, 30, 30, null);

        }
        else if(stage == 1){

            octopus2.isAlive = true;
            g.drawImage(backgroundPlanet1, 0, 0, WIDTH, HEIGHT, null);
            g.drawImage(alien.aliveImage,alien.xpos,alien.ypos,alien.width,alien.height,null);
            g.drawImage(octopus2.aliveImage,octopus2.xpos,octopus2.ypos,octopus2.width,octopus2.height,null);
            saturn.isAlive = false;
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
            for (int i = 0; i < octopus1.length; i++) {
                octopus1[i].isAlive = false;
            }
            for (int i = 0; i < jupiter1.length; i++) {
                jupiter1[i].isAlive = true;
                g.drawImage(alien.aliveImage,alien.xpos,alien.ypos,alien.width,alien.height,null);
                g.drawImage(jupiter1[i].aliveImage,jupiter1[i].xpos,jupiter1[i].ypos,jupiter1[i].width,jupiter1[i].height,null);
                purpleFlower.isAlive = true;
                g.drawImage(purpleFlower.aliveImage,purpleFlower.xpos,purpleFlower.ypos,purpleFlower.width,purpleFlower.height,null);
            }

        }
        else if (stage == 4){
            for (int i = 0; i < octopus1.length; i++) {
                octopus1[i].isAlive = false;
            }
            for (int i = 0; i < jupiter1.length; i++) {
                jupiter1[i].isAlive = false;
            }
            g.drawImage(backgroundPlanet3, 0, 0, WIDTH, HEIGHT, null);
            g.drawImage(alien.aliveImage,alien.xpos,alien.ypos,alien.width,alien.height,null);
            for (int i = 0; i < mars1.length; i++) {
                mars1[i].isAlive = true;
                g.drawImage(mars1[i].aliveImage,mars1[i].xpos,mars1[i].ypos,mars1[i].width,mars1[i].height,null);
            }
            pinkFlower.isAlive = true;
            g.drawImage(pinkFlower.aliveImage,pinkFlower.xpos,pinkFlower.ypos,pinkFlower.width,pinkFlower.height,null);
        }
        else if (stage == 5){
            g.drawImage(finalWinScreen, 0, 0, WIDTH, HEIGHT, null);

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
        System.out.println(Jupiter.hitbox.contains(mouseX,mouseY));
        System.out.println(Jupiter.isAlive);
        System.out.println(stage);
        if (saturn.hitbox.contains(mouseX,mouseY)){
            System.out.println("Clicked on Planet");
        }
        else if (star.hitbox.contains(mouseX,mouseY) && star.isAlive == true && stage ==2){
            stage = 0;
            System.out.println("clicked on star");
        }
        else if (Jupiter.hitbox.contains(mouseX,mouseY) && Jupiter.isAlive == true && stage ==0){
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
        if (saturn.hitbox.contains(mouseX,mouseY)){
            System.out.println("Clicked on Planet");
            stage = 1;
        }
        /*
        else if(star.hitbox.contains(mouseX,mouseY) && star.isAlive == true && stage ==2){
            stage = 1;
        }*/
        else if ( Jupiter.hitbox.contains(mouseX,mouseY) && Jupiter.isAlive == true && stage == 0){
            stage = 3;
        }
        else if ( Mars.hitbox.contains(mouseX,mouseY) && Mars.isAlive == true && stage == 0){
            stage = 4;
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

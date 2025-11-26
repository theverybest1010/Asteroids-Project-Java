import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.geom.Point2D;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Asteroids is a subclass of Game in which all the important work is in the paint method.
 * NOTE: This class is the metaphorical "main method" of your program; it is your control center.
 */
public class Asteroids extends Game implements KeyListener {

   public static int WIDTH = 800;
   public static int HEIGHT = 600;
   private boolean initialized = false;

   private Ship ship;
   // Magic code to make the rendering look better
   private boolean forward;
   private boolean left;
   private boolean right;

   private int delay;

   private boolean gameOver;

   private boolean shoot;

   private double positionX;

   private double positionY;

   private int counter = 0;
   private List<Bullet> bullets;
   private List<Asteroid> asteroids;

   private List<Star> stars;

   private Clip pewpewClip;

   private static final RenderingHints HINTS;
   static {
      HINTS = new RenderingHints(RenderingHints.KEY_ANTIALIASING,
              RenderingHints.VALUE_ANTIALIAS_ON);
      HINTS.put(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      HINTS.put(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
   }
   /**
    * Constructs a new {@code Asteroids} game instance. Initializes the game components, including the
    * player's ship, asteroids, bullets, and stars. Sets up the game window and key listeners for player
    * controls. Loads the shooting sound effect.
    * @throws LineUnavailableException If a line cannot be opened because it is unavailable.
    * @throws UnsupportedAudioFileException If the audio file is not supported.
    * @throws IOException If an I/O error occurs during reading the sound file.
    */

   public Asteroids() throws LineUnavailableException, UnsupportedAudioFileException, IOException {
      super("Asteroids!",WIDTH,HEIGHT);
      addKeyListener(this);

      ship = new Ship(new Point2D.Double(WIDTH/2,HEIGHT/2), 0 );

      // Add any necessary initialization
      forward = false;
      left = false;
      right = false;
      shoot = false;
      delay = 0;

      pewpewClip = AudioSystem.getClip();
      pewpewClip.open(AudioSystem.getAudioInputStream(new File("pew pew.wav")));


      // Make sure this line is last in the constructor
      initialized = true;
      gameOver = false;

      asteroids = new ArrayList<Asteroid>();
      while (asteroids.size()<12) {
         positionX = Math.random() * WIDTH;
         positionY = Math.random() * HEIGHT;
         asteroids.add(new Asteroid(new Point2D.Double(positionX, positionY), Math.random() * 360));
           if ((positionX < WIDTH / 3 && positionX > (WIDTH / 3) *2 ) && (positionY < HEIGHT / 3 &&          positionY > (HEIGHT / 3) * 2)){
            asteroids.add(new Asteroid(new Point2D.Double(positionX, positionY), Math.random() * 360));
         }
      }
      bullets = new ArrayList<Bullet>();
      stars = new ArrayList<Star>();
      for (int i = 0; i < 120; i++){
         double pointX = Math.random() * WIDTH;
         double pointY = Math.random() * HEIGHT;
         stars.add(new Star(new Point2D.Double(pointX,pointY)));
      }

   }

   /**
    *
    * @param args
    * @throws UnsupportedAudioFileException If the audio file format is not supported.
    * @throws LineUnavailableException If a line suitable for the audio file cannot be opened.
    * @throws IOException If an I/O error occurs during reading the sound file.
    */
   public static void main (String[] args) throws UnsupportedAudioFileException, LineUnavailableException, IOException {

      Asteroids a = new Asteroids();
      a.repaint();
   }

   /**
    * paintComponent is the main stage for the game. Everything that needs to be drawn or created is here,
    * is responsible for painting the ship, bullets, asterioids, stars.
    * @param brush the <code>Graphics</code> object to protect. This object will draw the entire game.
    */
   @Override
   public void paintComponent(Graphics brush) {
      if (brush instanceof Graphics2D) {
         Graphics2D graphics = (Graphics2D) brush;
         graphics.addRenderingHints(HINTS);
      }

      // Only draw after initialization
      if (initialized) {
         // Paints background black
         brush.setColor(Color.black);
         brush.fillRect(0, 0, width, height);
         brush.setColor(Color.green);
         brush.setFont(new Font("Helvetica",Font.ITALIC,25));
         brush.drawString((""+counter), 60, 50);



         if (!gameOver) {
            // Add update and draw code here
            brush.setColor(Color.WHITE);
            ship.paint(brush);



            ship.thrust(forward);
            if (right) {
               ship.rotate(5);
            }
            if (left) {
               ship.rotate(-5);
            }

            ship.update();
            for (Asteroid a : asteroids) {
               a.paint(brush);
               a.update();
            }

            for (int i = 0; i < asteroids.size(); ++i) {
               if (ship.intersects(asteroids.get(i))) {
                  //brush.setColor(Color.blue);
                  //brush.fillRect(0, 0, width, height);
                  gameOver = true;

               }
            }
         } else if (asteroids.size()!=0){
            brush.setColor(Color.magenta);
            brush.setFont(new Font("Roboto",Font.BOLD, 80));
            brush.drawString("GAME OVER",(WIDTH/5),(HEIGHT/2));
           brush.setFont(new Font("Helvetica", Font.ITALIC, 45));
            brush.drawString((" FINAL SCORE: " + counter), (WIDTH/5), (int) (HEIGHT/1.7));
         }

         if (shoot && delay == 0)  {
            bullets.add(ship.shoot());
            delay = 10;
            pewpewClip.loop(1);
         }
         if (delay > 0){
            delay--;
        }
         for (Bullet b : bullets){
            b.paint(brush);
            b.update();
         }for (Asteroid asteroid : asteroids){
            for (Bullet bullet : bullets){
               if (bullet.intersects(asteroid)){
                  bullet.setDestroyBullet();
                  asteroid.setDestroyAsteroid();
                  counter++;
                  }
            }
         }

         Iterator<Bullet> bulletIterator = bullets.iterator();
         Iterator<Asteroid> asteroidIterator = asteroids.iterator();
         while(asteroidIterator.hasNext()){
            if(asteroidIterator.next().getDestroyAsteroid()){
               asteroidIterator.remove();
            }
         }
         while(bulletIterator.hasNext()){
            if(bulletIterator.next().getDestroyBullet()){
               bulletIterator.remove();
            }
         }

         for (Star star: stars){
            star.paint(brush);
         }

         if (asteroids.size()==0){
            gameOver=true;
            brush.setColor(Color.magenta);
            brush.setFont(new Font("Roboto",Font.BOLD, 80));
            brush.drawString("YOU WON!!!",(WIDTH/5),(HEIGHT/2));

        }
      }
      }

   /**
    * Controls all the keys being pressed during the game
    * up: ship moves upward
    * down: ship moves downward
    * left: rotates the sip
    * right: rotates the ship
    * space: shoots the bullets from the ship
    * @param e the event to be processed
    */


   @Override
   public void keyPressed(KeyEvent e) {
      // Add code to respond to key presses
    if (e.getKeyCode()==KeyEvent.VK_RIGHT){
       right = true;
    } else if (e.getKeyCode()==KeyEvent.VK_LEFT) {
       left = true;
    } else if (e.getKeyCode()==KeyEvent.VK_UP) {
       forward = true;
    } if (e.getKeyCode()==KeyEvent.VK_SPACE){
       shoot = true;
      }
   }

   /* Ignore the methods below. */
   @Override
   public void keyTyped(KeyEvent e) {}

   /**
    * Controls when a key pressed is released.
    * up: release stops the upward movement of the ship.
    * down: release stops the downward movement of the ship.
    * left: release stops rotating the ship to the left.
    * right: release stops rotating the ship to the right.
    * space: release stops the shooting of the bullets.
    *
    * @param e the event to be processed
    */

   @Override
   public void keyReleased(KeyEvent e) {
      if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
         right = false;
      } else if (e.getKeyCode() == KeyEvent.VK_LEFT) {
         left = false;
      } else if (e.getKeyCode() == KeyEvent.VK_UP) {
         forward = false;
      }if (e.getKeyCode()==KeyEvent.VK_SPACE){
         shoot = false;
      }
   }
}
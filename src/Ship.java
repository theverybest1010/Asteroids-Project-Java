import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;

public class Ship extends Polygon {
    /**
     * Creates a polygon with the specified shape, position, and rotation.
     * This class represents the player's ship in the game. The ship has a position, and a rotation.
     * Movement is influenced by user input to either move forwards, backwords, or rotates.
     *
     * @param position location of the center point of the polygon
     * @param rotation orientation of the polygon
     */
   private Boolean forward;
   private Point2D.Double velocity;
    public Ship(Point2D.Double position, double rotation) {

        super(returnPoints(),position, rotation);
        velocity= new Point2D.Double(0.0,0.0);
    }

    /**
     *
     * @return an array of Point2D.Double defining the ship's shape
     */
    private static Point2D.Double[] returnPoints(){
        Point2D.Double[] points = new Point2D.Double[7];
       points[0] =new Point2D.Double(25,8);
        points[1] = new Point2D.Double(35,15);
       points[2] =new Point2D.Double(50,15);
       points[3] =new Point2D.Double(65,20);
       points[4] =new Point2D.Double(50,25);
      points[5] =new Point2D.Double(35,25);
        points[6] =new Point2D.Double(25,32);
      return points;
   }

    /**
     * Override this method to update the object every frame.
     * Updates the ship's position based on its velocity.
     * If the ship moves out of the boundaries of the game, it will reappear on the opposite side.
     * The ship accelerates when it moves forward or backwards.
     *
     */
    @Override
    public void update() {
        if (forward) {
            accelerate(0.08 );
        }
        position.x+= velocity.x;
        position.y+= velocity.y;
        if (position.x > Asteroids.WIDTH){
            position.x-=Asteroids.WIDTH;
        }if (position.y > Asteroids.HEIGHT){
            position.y -=Asteroids.HEIGHT;
        }if (position.x<0){
            position.x+=Asteroids.WIDTH;
        }if (position.y<0){
            position.y+=Asteroids.HEIGHT;
        }
    }

    /**
     *
     * @param acceleration the ammount by which the ships accelerate.
     */
    public void accelerate(double acceleration){
       velocity.x += acceleration*(Math.cos(Math.toRadians(rotation)));
       velocity.y += acceleration*(Math.sin(Math.toRadians(rotation)));
    }

    /**
     *
     * @param brush object used for drawing
     * Override this method to paint the object every frame.
     */
    @Override
    public void paint(Graphics brush) {
        outline(brush,Color.BLUE);

    }

    /**
     *
     * @param value to enable forward thrust.
     */
    public void thrust(boolean value){
        forward = value;
    }

    /**
     *
     * @return a new object representing the bullet fired by the ship.
     */
    public Bullet shoot(){
       Point2D.Double[] startPoints = getPoints();
        return new Bullet(new Point2D.Double(startPoints[3].x, startPoints[3].y),8 ,rotation );
    }
}
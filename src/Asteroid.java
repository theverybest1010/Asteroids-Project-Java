import java.awt.*;
import java.awt.geom.Point2D;

public class Asteroid extends Polygon{
     /**
     * Creates a polygon with the specified shape, position, and rotation.
     * This class represents the asteroids in the game. Each asteroid has a shape, position, and rotation.
     * The shape of the asterioids is determined by a set of points.
     *
     * @param position location of the center point of the polygon
     * @param rotation orientation of the polygon
     */


     private boolean destroyAsteroid;
    public Asteroid(Point2D.Double position, double rotation) {
        super(returnPoints(),position, rotation);
        destroyAsteroid=false;
    }

    /**
     *
     * @return an array of Point2D.Double defining the asteroid's shape
     */
    private static Point2D.Double[] returnPoints(){
        Point2D.Double[] points = new Point2D.Double[12];
        points[0] = new Point2D.Double(424.66, 302.42);
        points[1] = new Point2D.Double(420.11, 312.12);
        points[2] = new Point2D.Double(410.91, 323.32);
        points[3] = new Point2D.Double(398.31, 325.25);
        points[4] = new Point2D.Double(386.77, 318.18);
        points[5] = new Point2D.Double(376.38, 315.59);
        points[6] = new Point2D.Double(377.81, 301.10);
        points[7] = new Point2D.Double(375.85, 283.27);
        points[8] = new Point2D.Double(389.49, 278.35);
        points[9] = new Point2D.Double(400.98, 279.87);
        points[10] = new Point2D.Double(413.53, 275.77);
        points[11] = new Point2D.Double(426.92, 287.11);
        return points;

    }

    /**
     * Override this method to update the object every frame.
     * Updates the asteroid's position based on  its rotation.
     * If the asteroid moves out of boundaries of the game, it will reappear on the opposite side.
     */
    @Override
    public void update() {
        position.x += (Math.cos(Math.toRadians(rotation)));
        position.y += (Math.sin(Math.toRadians(rotation)));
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
     * @param brush used for drawing the asteroid.
     * Override this method to paint the object every frame.
     */
    @Override
    public void paint(Graphics brush) {
        //fill(brush, Color.RED);
        outline(brush, Color.RED);

    }

    public void setDestroyAsteroid() {
        destroyAsteroid = true;

    }

    public boolean getDestroyAsteroid(){
        return destroyAsteroid;
    }


}


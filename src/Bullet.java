import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.geom.Point2D;

public class Bullet extends Circle{
    /**
     * Creates a circle with the specified position and diameter.
     * This class represents a bullet in the game which extends the capabilities
     * of a circle. Each bullet has a position, diameter, and rotation.
     * @param position location of the center of the circle
     * @param diameter diameter of the circle
     *
     */

    private boolean destroyBullet;
    private boolean shoot;

    private double rotation;

    /**
     *
     * @param position location of the center of the circle
     * @param diameter dimater of the circle
     * @param rotation rotation of the circle
     */
    public Bullet(Point2D.Double position, double diameter, double rotation) {
        super(position, diameter);
        this.rotation=rotation;
        destroyBullet=false;

    }

    /**
     *
     * Override this method to update the object every frame.
     *
     */
    @Override
    public void update() {
        position.x += 5* (Math.cos(Math.toRadians(rotation)));
        position.y += 5* (Math.sin(Math.toRadians(rotation)));

    }
    /**
     * Override this method to paint the object every frame.
     */
    @Override
    public void paint(Graphics brush) {
        //fill(brush, Color.WHITE);
        outline(brush, Color.magenta);
    }


    public void setDestroyBullet() {
       destroyBullet = true;

    }

    public boolean getDestroyBullet(){
        return destroyBullet;
    }
}


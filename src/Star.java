import java.awt.*;
import java.awt.geom.Point2D;

public class Star extends Circle{
    /**
     * Creates a circle with the specified position and diameter.
     * This class represents the stars in the game's background. Each star has
     * a position and a diameter.
     *
     * @param position location of the center of the circle
    // * @param diameter of the circle
     */
    public Star(Point2D.Double position) {
        super(position, 2);

    }

    /**
     *
     * Override this method to update the object every frame.
     */
    @Override
    public void update() {

    }

    /**
     *
     * @param brush The color of the stars are white.
     */
    @Override
    public void paint(Graphics brush) {
        fill(brush, Color.WHITE);
        outline(brush, Color.WHITE);
    }

}

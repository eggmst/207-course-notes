/**
 * Rectange class
 */
public class Rectangle {
    private double width; // rectangle width
    private double height; // rectangle height

    /**
     * Constructor initialises the rectangle
     * @param w
     * @param h
     */
    public Rectangle(final double w, final double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Return area of the rectangle
     * @return area as a double
     */
    public double area() {
        return width * height;
    }

    /**
     * scales the rectangle
     * @param factor
     */
    public void scale(final double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Returns if this rectangle has a learger area than the other rectangle
     * @param other
     * @return if it bigger
     */
    public boolean isLargerThan(final Rectangle other) {
        return area() > other.area();
    }
}

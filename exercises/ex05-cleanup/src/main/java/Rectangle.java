/**
 * Rectange class.
 */
public class Rectangle {
  private double width; // rectangle width
  private double height; // rectangle height

  /**
   * Constructor initialises the rectangle.
   *
   * @param w meow meow
   * @param h meow
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Return area of the rectangle.
   *
   * @return area as a double
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor meow
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns if this rectangle has a learger area than the other rectangle.
   *
   * @param other meow
   *
   * @return if it bigger
   */
  public boolean isLargerThan(final Rectangle other) {
    return area() > other.area();
  }
}

/**
 * Rectangle class
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Constructor initialises the rectangle
     * @param w
     * @param h
     */
    public Rectangle(double w,double h){
        this.width=w;
        this.height=h;
    }

    /**
     * Return area of the rectangle
     * @return
     */
    public double area(){
        return width*height;
    }

    /**
     * scales the rectangle
     * @param factor
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }

    /**
     * Returns if this rectangle has a learger area than the other rectangle
     * @param other
     * @return
     */
    public boolean isLargerThan(Rectangle other){
        return area() > other.area();
    }
}

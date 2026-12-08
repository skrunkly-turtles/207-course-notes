/**
 * This is the answer to exercise 5
 */
public class Rectangle {

  private double width;
  private double height;

  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   *
   * @return Returns the area of the rectangle object.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor Scales rectangle by factor.
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   *
   * @param other Checks if this rectangle is larger than other.
   * @return Returns a boolean.
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}

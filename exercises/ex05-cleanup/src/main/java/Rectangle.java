/**
 * This is the answer to exercise 5.
 */
public class Rectangle {

  private double width;
  private double height;

  /**
   * Constructs a rectangle with the given dimensions.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Computes the area of the rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the factor by which to scale the width and height
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks whether this rectangle is larger than another.
   *
   * @param other the rectangle to compare against
   * @return true if this rectangle's area is greater than other's area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
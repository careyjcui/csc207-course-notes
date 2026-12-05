/**
 * A class to represent a rectangle.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * creates a rectangle with the specified width and height.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * returns the area of this rectangle.
   *
   * @return the area of this rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle.
   *
   * @param factor the multiplier by which the rectangle is scaled
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * returns whether this rectangle has a larger area than another rectangle.
   *
   * @param other the rectangle to compare area with
   * @return true if this rectangle has a larger area and false otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}

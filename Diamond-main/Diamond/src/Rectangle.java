public class Rectangle {
  private double x, y, width, height;

  public Rectangle(double x, double y, double width, double height){
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
  }
  public void calcArea(){
    System.out.println("Area: " + width * height);
  }
  public void calcPerimeter(){
    System.out.println("Perimeter: " + (2*height + 2*width));
  }
}

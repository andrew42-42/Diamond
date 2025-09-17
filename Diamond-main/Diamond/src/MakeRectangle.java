public class MakeRectangle {
  public static void main(String [] args){
    Rectangle rect1 = new Rectangle(2, 5, 10, 12);
    rect1.calcArea();
    rect1.calcPerimeter();

    Rectangle rect2 = new Rectangle(3, 6, 1000, 2);
    rect2.calcArea();
    rect2.calcPerimeter();
  }
  
}

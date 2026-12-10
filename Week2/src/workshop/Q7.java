package workshop;
abstract class Shape{
	abstract void area();
	}
class Circle extends Shape{
	@Override
	public void  area() {
		System.out.println("This is a arera of circle");
	}
}
class Rectangle extends Shape{
	@Override
	public void area() {
		System.out.println("This is a arera of Rectangle");	
	}
}
public class Q7 {
public static void main (String[] args) {
	Circle c = new Circle();
	Rectangle r = new Rectangle();
	c.area();
	r.area();
}
}

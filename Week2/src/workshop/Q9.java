package workshop;
interface Runnable{
	void run();
	
}
class Car1 implements Runnable{
	@Override
	public void run() {
		System.out.println("Car is running");
		
	}
}
public class Q9 {

	public static void main(String[] args) {
		Car1 c1 = new Car1();
		c1.run();
	}
}

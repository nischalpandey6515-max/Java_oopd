package workshop;


class Vechile{
	void start() {
		System.out.println("V runs");
	}
}

class Car extends Vechile{
	@Override
	void start() {
		super.start();
		System.out.println("car runs");
	}
}
public class Q6 {

	public static void main(String[] args) {
		Car c = new Car();
		c.start();

	}

}

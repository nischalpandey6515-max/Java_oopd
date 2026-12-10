package workshop;

;

class vechile{
	void start(){
	}
}
	class car extends vechile{
		@Override 
		void start() {
			System.out.print("Car started");
		}
	}

public class Q1 {
	
public static void main(String[] args) {
	car c = new car();
	c.start();
	
	}

}

package workshop;



class Animal{
	void sound() {
		
	}
}
class dog extends Animal{
	@Override
	void sound() {
		System.out.println("bark");
	}
}
class cat extends Animal{
	@Override
	void sound() {
		System.out.println("Meow");
	}
}

public class Q3 {
public static void main(String[] args) {
	dog d = new dog();
	cat c = new cat();
	d.sound();
	c.sound();
}
}

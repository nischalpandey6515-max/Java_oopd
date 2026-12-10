package workshop;



interface Flayable{
	void Fly();
	}

class Bird  implements Flayable{
	@Override
	public void Fly() {
		System.out.println("Birds flying");
	}
}
class Animal1{
	void eat() {
		System.out.println("Animals eating");
	}
}
class Eagle extends Animal1 implements Flayable{
	@Override
	public void Fly() {
		System.out.println("Eagle is flying");
	}
}
public class Q4 {

	public static void main(String[] args) {
		Eagle E = new Eagle();
		E.eat();
		E.Fly();

	}

}

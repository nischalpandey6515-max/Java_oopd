package workshop;

class Animal1{
	Animal1(){
		System.out.println("Animal created");
	}
}
class Dog1 extends  Animal1{
	Dog1(){
		super();
	System.out.println("Dog created");
	}
	
}

public class Q5 {

	public static void main(String[] args) {
	new Dog1();
	

	}

}
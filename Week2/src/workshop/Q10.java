package workshop;
interface Swimable {
	void swim();
}
interface Flyable1 {
	void Fly();
}
class Duck implements Swimable, Flyable1{
public void swim() {
	System.out.println("Ducks can swim");
}
@Override 
public void Fly(){
	System.out.println("Ducks can fly");
}
}
public class Q10 {
public static void main(String[] args) {
	Duck d = new Duck();
	d.Fly();
	d.swim();
}
}

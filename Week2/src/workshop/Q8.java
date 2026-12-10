package workshop;
abstract class Appliance{
	 void turnOn(){
	 System.out.println("Appliance is turned on");
}
	 abstract void operate();
}
class WashingMachine extends Appliance {
    void operate() {
        System.out.println("Washing machine is washing clothes");
    }
}

public class Q8 {

	public static void main(String[] args) {
		WashingMachine w = new WashingMachine();

        w.turnOn();
        w.operate();

	}

}
package workshop;

interface A {
    default void show() {
        System.out.println("Default method of A");
    }
}

interface B {
    default void show() {
        System.out.println("Default method of B");
    }
}

class C implements A, B {
    public void show() {
        A.super.show();
        B.super.show();
        System.out.println("Default method conflict resolved");
    }
}
public class Q12 {

	public static void main(String[] args) {
		C obj = new C();
        obj.show();

	}

}

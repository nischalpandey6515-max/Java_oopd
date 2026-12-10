package Week1;
import java.util.*;
public class Q10 {
	public static void main (String[] args) {
		Scanner output = new Scanner(System.in);
		System.out.println("Quantity :");
		int q = output.nextInt();
		System.out.println("Price :");
		double p = output.nextDouble();
		double total = q*p;
		System.out.println("Total cost :"+total);
		output.close();
	}
}

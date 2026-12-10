package Week1;
import java.util.*;
public class Q7 {
	public static void main (String[] args) {
	Scanner output = new Scanner(System.in);
	
	System.out.println("enter the priciple :");
	double p = output.nextDouble();
	
	System.out.println("enter the interest  rate:");
	double t= output.nextDouble();
	
	System.out.println("enter the time:");
	double r = output.nextDouble();
	
	double interest = p*t*r /100;
	System.out.println("The interest  amount is  =" + interest);
	
	output.close();
	}
}

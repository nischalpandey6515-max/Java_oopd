package Week1;
import java.util.*;
public class Q6 {
	public static void main (String[] args) {
	Scanner output = new Scanner(System.in);
	System.out.println("Enter the tempeture is ");
	double c =output.nextDouble();
	double f  = c*9/5+32;
	System.out.println("The output is :"+f);
	output.close();
	}
}

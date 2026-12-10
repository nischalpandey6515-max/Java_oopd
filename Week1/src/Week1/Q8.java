package Week1;
import  java.util.*;
public class Q8 {
	public static void main (String[] args) {
	Scanner output = new Scanner(System.in);
	System.out.println("Enter the First number  :");
	double a = output.nextDouble();
	System.out.println("Enter the Second number :");
	double b = output.nextDouble();
	double add = a+b;
	double diff = a-b;
	double divison = a/b;
	double product = a*b ;
	System.out.println("The output is  :"+add);
	System.out.println("The output is  :"+diff);
	System.out.println("The output is  :"+divison);
	System.out.println("The output is  :"+product);
	output.close();
	}
}

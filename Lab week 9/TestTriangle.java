package LABWEEK9;
import java.util.Scanner;
public class TestTriangle {
public static void main(String []args) {
	Scanner input = new Scanner(System.in);
	System.out.println("Enter three sides: ");
	double s1 = input.nextDouble();
	double s2 = input.nextDouble();
	double s3 = input.nextDouble();
	
System.out.println("Enter the color: ");
String color = input.nextLine();
System.out.println("Is it filled or not (true/false)");
boolean filled = input.nextBoolean();
Triangle t = new Triangle(s1, s2, s3);
t.setColor(color);
t.setFilled(filled);

System.out.println("Area: " + t.getArea() );
System.out.println("Color: " + t.getColor());
System.out.println("Perimeter: " + t.getPerimeter());
System.out.println("Filled? " + t.isFilled());

}
	
	
}

package LABWEEK9;
import java.util.Scanner;
public class Square extends GeoMetricObject implements Colorable{
private double side;
Scanner in = new Scanner(System.in);
public Square(int i) {
	side = 0;
}
public Square(double d) {
	// TODO Auto-generated constructor stub
}
public double getSide() {
	return side;
}
public void setSide(double side) {
	this.side = side;
}
public void howToColor(){
	System.out.println("Color all four side.");	
}
public double getArea() {
	return side * side;
}
public double getPerimeter() {
	return 4 * side;
}
	
}

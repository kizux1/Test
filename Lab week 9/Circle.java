package LABWEEK9;

public class Circle extends GeoMetricObject{
	private double radius;
	
public Circle(int i) {
		// TODO Auto-generated constructor stub
	}
public double getArea() {
	return radius * radius * Math.PI;
}
public double getPerimeter() {
	return radius * 2 * Math.PI;
}

}


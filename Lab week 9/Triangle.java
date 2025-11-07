package LABWEEK9;

public class Triangle extends GeoMetricObject{
private double side1, side2, side3;
public Triangle(double s1, double s2, double s3) {
	this.side1 = s1;
	this.side2 = s2;
	this.side3 = s3;
}
public double getS1() {
	return side1;
}
public void setS1(double side1) {
	this.side1 = side1;
}
public double getS2() {
	return side2;
}
public void setS2(double side2) {
	this.side2 = side2;
}
public double getS3() {
	return side3;
}
public void setS3(double side3) {
	this.side3 = side3;
}
public double getArea() {
	double s = (side1 + side2 + side3) / 2;
	return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
}
public double getPerimeter() {
	return side1 + side2 + side3;
	
}


}


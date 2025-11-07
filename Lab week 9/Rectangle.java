package LABWEEK9;

public class Rectangle extends GeoMetricObjectQ2 {
    private double width, height;
    
    public Rectangle(double w, double h) {
    	width = w; height = h;
   	}
    public double getArea() {
    	return width * height;
    }
    public double getPerimeter() {
    	return 2 * (width + height); 
    }
    }
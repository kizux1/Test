package LABWEEK9;

public class TestColorable {
    public static void main(String[] args) {
        GeoMetricObject[] objects = {
            new Square(5),
            new Square(2),
            new Square(1.5),
            new Circle(1)
        };
        for (GeoMetricObject obj : objects) {
            System.out.println("Area: " + obj.getArea());
            if (obj instanceof Colorable) {
                ((Colorable)obj).howToColor();
            }
        }
    }
}
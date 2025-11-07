package LABWEEK9;

public class TestComparble {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(4, 5);
        Rectangle r2 = new Rectangle(6, 3);
        GeoMetricObjectQ2 larger = GeoMetricObjectQ2.max(r1, r2);
        System.out.println("Larger rectangle area: " + larger.getArea());
    }
}
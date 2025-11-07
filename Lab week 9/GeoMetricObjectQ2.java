package LABWEEK9;

public abstract class GeoMetricObjectQ2 implements Comparable<GeoMetricObjectQ2> {
    
    public abstract double getArea();

    @Override
    public int compareTo(GeoMetricObjectQ2 o) {
        return Double.compare(this.getArea(), o.getArea());
    }

    public static GeoMetricObjectQ2 max(GeoMetricObjectQ2 o1, GeoMetricObjectQ2 o2) {
        return (o1.compareTo(o2) >= 0) ? o1 : o2;
    }
}
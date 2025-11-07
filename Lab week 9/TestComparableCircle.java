package LABWEEK9;

public class TestComparableCircle {
    public static void main(String[] args) {
        ComparableCircle c1 = new ComparableCircle(2.5);
        ComparableCircle c2 = new ComparableCircle(3.0);
        ComparableCircle larger = (c1.compareTo(c2) >= 0) ? c1 : c2;
        System.out.println("Larger circle area: " + larger.getArea());
    }
}
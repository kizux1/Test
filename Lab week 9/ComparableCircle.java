package LABWEEK9;
public class ComparableCircle extends Circle implements Comparable<ComparableCircle> {
    public ComparableCircle(double r) {
    	super(); 
   
  }
    @Override
    public int compareTo(ComparableCircle o) {
        return Double.compare(this.getArea(), o.getArea());
    }
    }
    
package TaskCircleAreaCalculator;

public class Circle {
    double radius;

    public Circle(double radius) {
        this.radius = radius;



    }

    public double calculateArea() {
        System.out.println( " daire radiusu " +radius);
        return  Math.PI * radius *radius ;

    }
    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                '}';
    }
}

package TaskCircleAreaCalculator;

public class Main {
    public static void main(String[] args) {
        Circle circle=new Circle(5);
        Circle circle1=new Circle(2);
        System.out.println( "Daire sahesi " +circle.calculateArea() + " "+  "Daire sahesi " + circle1.calculateArea());

    }
}

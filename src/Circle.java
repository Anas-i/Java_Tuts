import java.util.Scanner;

class Circle {
    double radiusInMm;

     Circle(double radiusInMm) {
        this.radiusInMm = radiusInMm;
    }

    double getCircumference (){
        return (2 * Math.PI * radiusInMm);
    }

    double getArea (){
        return (Math.PI * Math.pow(radiusInMm , 2));
    }

    @Override
    public String toString() {
        return "Circle properties: {" +
                "Radius in mm = " + radiusInMm +
                ", Circumference in mm = " + getCircumference() +
                ", Area in mm = " + getArea() +
                '}';
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the world of Circle\n");
        System.out.print("Please enter your radius: ");
        double radius = input.nextDouble();
        Circle circle = new Circle(radius);
        System.out.println(circle);
    }
}

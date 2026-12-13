import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;

class Circle {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return Math.PI * this.radius * this.radius;
    }

    double circumference() {
        return 2 * Math.PI * this.radius;
    }

    public String toString() {
        return String.format(Locale.US, "%.2f %.2f", area(), circumference());
    }
}

public class Task6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Circle> circles = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            circles.add(new Circle(sc.nextDouble()));
        }

        for (Circle c : circles) {
            System.out.println(c);
        }
    }
}
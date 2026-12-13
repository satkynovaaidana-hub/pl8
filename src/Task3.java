import java.util.Scanner;
import java.util.ArrayList;

class Rectangle {
    int width, height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    int area() {
        return this.width * this.height;
    }
}

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Rectangle> rectangles = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            rectangles.add(new Rectangle(sc.nextInt(), sc.nextInt()));
        }

        for (Rectangle r : rectangles) {
            System.out.println(r.area());
        }
    }
}
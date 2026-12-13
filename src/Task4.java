import java.util.Scanner;
import java.util.ArrayList;

class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }

    int getTemperature() {
        return this.value;
    }

    public String toString() {
        return this.city + " " + this.value;
    }
}

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Temperature> records = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            records.add(new Temperature(sc.next(), sc.nextInt()));
        }

        int max = records.get(0).getTemperature();
        for (Temperature t : records) {
            if (t.getTemperature() > max) {
                max = t.getTemperature();
            }
        }

        for (Temperature t : records) {
            if (t.getTemperature() == max) {
                System.out.println(t);
            }
        }
    }
}
import java.util.ArrayList;
import java.util.Collections;

class Date implements Comparable<Date> {
    private int day;
    private int month;
    private int year;

    private static final String[] MONTH_NAMES = {
            "", "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };

    private static final String[] DAY_NAMES = {
            "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"
    };

    public Date() {
        this.day = 1;
        this.month = 1;
        this.year = 2000;
    }

    public Date(int day, int month, int year) {
        if (isValid(day, month, year)) {
            this.day = day;
            this.month = month;
            this.year = year;
        } else {
            System.out.println("Warning: Invalid date (" + day + "/" + month + "/" + year + "). Setting default 01/01/2000.");
            this.day = 1;
            this.month = 1;
            this.year = 2000;
        }
    }

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    private static int daysInMonth(int month, int year) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return -1;
        }
    }

    private static boolean isValid(int d, int m, int y) {
        if (y < 1 || y > 9999 || m < 1 || m > 12) {
            return false;
        }
        int maxDays = daysInMonth(m, y);
        return d >= 1 && d <= maxDays;
    }

    public boolean isValidDate() {
        return isValid(this.day, this.month, this.year);
    }

    public boolean updateDate(int d, int m, int y) {
        if (isValid(d, m, y)) {
            this.day = d;
            this.month = m;
            this.year = y;
            return true;
        } else {
            System.out.println("Error: Cannot update to invalid date (" + d + "/" + m + "/" + y + ").");
            return false;
        }
    }
    private long toDays() {
        long totalDays = 0;
        for (int y = 1; y < year; y++) {
            totalDays += isLeapYear(y) ? 366 : 365;
        }
        for (int m = 1; m < month; m++) {
            totalDays += daysInMonth(m, year);
        }
        totalDays += (day - 1);
        return totalDays;
    }

    public String getDayOfWeek() {
        int dayIndex = (int) ((toDays() + 1) % 7);
        return DAY_NAMES[dayIndex];
    }

    public long calculateDifference(Date otherDate) {
        if (otherDate == null) {
            throw new IllegalArgumentException("Other date cannot be null.");
        }
        return Math.abs(this.toDays() - otherDate.toDays());
    }

    public void printDate() {
        System.out.println(MONTH_NAMES[month] + " " + day + ", " + year);
    }

    @Override
    public int compareTo(Date other) {
        if (this.year != other.year) {
            return Integer.compare(this.year, other.year);
        }
        if (this.month != other.month) {
            return Integer.compare(this.month, other.month);
        }
        return Integer.compare(this.day, other.day);
    }

    @Override
    public String toString() {
        return MONTH_NAMES[month] + " " + day + ", " + year;
    }
}

public class Tasl11 {
    public static void main(String[] args) {
        Date validDate1 = new Date(1, 1, 2023);
        Date leapDay = new Date(29, 2, 2024);
        Date invalidDate1 = new Date(29, 2, 2023);
        Date invalidDate2 = new Date(31, 4, 2023);

        System.out.println("Valid date 1: " + validDate1 + " (isValid: " + validDate1.isValidDate() + ")");
        System.out.println("Leap day: " + leapDay + " (isValid: " + leapDay.isValidDate() + ")");
        System.out.println("Fallback invalidDate1: " + invalidDate1);
        System.out.println("Fallback invalidDate2: " + invalidDate2);

        System.out.println("\n--- Updating dates ---");
        validDate1.updateDate(15, 8, 2024);
        System.out.print("Updated date: ");
        validDate1.printDate();
        validDate1.updateDate(32, 13, 2024);
        System.out.println("\n--- Day of week ---");
        System.out.println(validDate1 + " -> " + validDate1.getDayOfWeek());
        System.out.println(leapDay + " -> " + leapDay.getDayOfWeek());
        System.out.println("\n--- Difference in days ---");
        Date dA = new Date(1, 1, 2024);
        Date dB = new Date(1, 3, 2024);
        System.out.println("Days between " + dA + " and " + dB + ": " + dA.calculateDifference(dB));
        System.out.println("\n--- Sorting ArrayList<Date> ---");
        ArrayList<Date> dates = new ArrayList<>();
        dates.add(new Date(10, 5, 2025));
        dates.add(new Date(1, 1, 2020));
        dates.add(new Date(20, 3, 2022));
        dates.add(new Date(5, 3, 2022));
        dates.add(new Date(15, 2, 2022));

        Collections.sort(dates);
        for (Date d : dates) {
            System.out.println(d);
        }
    }
}
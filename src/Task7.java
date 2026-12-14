import java.util.Scanner;

class Student {
    String name;
    int mathScore;
    int physicsScore;
    int chemistryScore;

    public Student(String name, int mathScore, int physicsScore, int chemistryScore) {
        this.name = name;
        this.mathScore = mathScore;
        this.physicsScore = physicsScore;
        this.chemistryScore = chemistryScore;
    }

    public double average() {
        return (mathScore + physicsScore + chemistryScore) / 3.0;
    }

    public boolean hasPassed() {
        return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
    }
}

public class Task7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int math = sc.nextInt();
            int physics = sc.nextInt();
            int chemistry = sc.nextInt();
            students[i] = new Student(name, math, physics, chemistry);
        }

        for (Student s : students) {
            if (s.hasPassed()) {
                System.out.println(s.name + " " + s.average());
            }
        }
        sc.close();
    }
}
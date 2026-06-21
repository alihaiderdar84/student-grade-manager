public class Student {

    private final String name;
    private final int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return this.name;
    }

    public int[] getMarks() {
        return this.marks;
    }

    public double getAverage() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    public String getGrade() {
        double average = getAverage();

        if (average >= 70) {
            return "A";
        } else if (average >= 60) {
            return "B";
        } else if (average >= 50) {
            return "C";
        } else if (average >= 40) {
            return "D";
        } else {
            return "Fail";
        }
    }

    public boolean hasPassed() {
        return getAverage() >= 40;
    }

    public String getPerformanceComment() {
        double average = getAverage();

        if (average >= 70) {
            return "Excellent";
        } else if (average >= 60) {
            return "Very good";
        } else if (average >= 50) {
            return "Good";
        } else if (average >= 40) {
            return "Pass, but improvement is required";
        } else {
            return "Improvement is required";
        }
    }
}

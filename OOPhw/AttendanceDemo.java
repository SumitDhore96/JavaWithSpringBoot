interface Attendance {
    void markAttendance();

    void displayAttendance();
}

class FullTimeEmployee implements Attendance {
    int days;

    public void markAttendance() {
        days++;
    }

    public void displayAttendance() {
        System.out.println("Days present: " + days);
    }
}

class PartTimeEmployee implements Attendance {
    int hours;

    public void markAttendance() {
        hours += 4;
    }

    public void displayAttendance() {
        System.out.println("Hours worked: " + hours);
    }
}

public class AttendanceDemo {
    public static void main(String[] args) {
        Attendance a = new FullTimeEmployee();
        Attendance b = new PartTimeEmployee();
        a.markAttendance();
        a.markAttendance();
        b.markAttendance();
        b.markAttendance();
        a.displayAttendance();
        b.displayAttendance();
    }
}
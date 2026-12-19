//ahsan

public class Attendance {
    private String enrollmentId;
    private String studentName;
    private String courseName;
    private int totalClasses;
    private int attendedClasses;

    public Attendance(String enrollmentId, String studentName, String courseName, int totalClasses, int attendedClasses) {
        setEnrollmentId(enrollmentId);
        setStudentName(studentName);
        setCourseName(courseName);
        setAttendanceCounts(totalClasses, attendedClasses);
    }

    public String getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(String enrollmentId) {
        if (enrollmentId == null || enrollmentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Enrollment ID cannot be empty.");
        }
        this.enrollmentId = enrollmentId.trim();
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        this.studentName = studentName.trim();
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }
        this.courseName = courseName.trim();
    }

    public int getTotalClasses() {
        return totalClasses;
    }

    public int getAttendedClasses() {
        return attendedClasses;
    }

    public void setAttendanceCounts(int totalClasses, int attendedClasses) {
        if (totalClasses <= 0) {
            throw new IllegalArgumentException("Total classes must be greater than 0.");
        }
        if (attendedClasses < 0 || attendedClasses > totalClasses) {
            throw new IllegalArgumentException("Attended classes must be between 0 and " + totalClasses + ".");
        }
        this.totalClasses = totalClasses;
        this.attendedClasses = attendedClasses;
    }

    public double getAttendancePercentage() {
        return (attendedClasses * 100.0) / totalClasses;
    }

    public boolean isShortage() {
        return getAttendancePercentage() < 75.0;
    }

    public String getAlertStatus() {
        return isShortage() ? "SHORTAGE ALERT" : "Normal";
    }
}
//ahsan

import java.util.ArrayList;

public class ReportManager {

    private StudentManager studentManager;
    private AcademicManager academicManager;
    private AttendanceManager attendanceManager;

    public ReportManager(StudentManager studentManager, AcademicManager academicManager, AttendanceManager attendanceManager) {
        this.studentManager = studentManager;
        this.academicManager = academicManager;
        this.attendanceManager = attendanceManager;
    }

    private Student findStudentById(String enrollmentId) {
        if (enrollmentId == null) {
            return null;
        }
        String targetId = enrollmentId.trim();
        for (Student s : studentManager.getAllStudents()) {
            if (s.getEnrollmentId() != null && s.getEnrollmentId().trim().equalsIgnoreCase(targetId)) {
                return s;
            }
        }
        return null;
    }

    private String resolveStudentName(Student s) {
        if (s == null) {
            return "Unknown Student";
        }
        if (s.getEnrollmentId() != null) {
            String targetId = s.getEnrollmentId().trim();
            for (Attendance a : attendanceManager.getAllRecords()) {
                if (a.getEnrollmentId() != null && a.getEnrollmentId().trim().equalsIgnoreCase(targetId)) {
                    return a.getStudentName();
                }
            }
        }
        return s.getFullName();
    }

    public double getStudentAverage(String enrollmentId) {
        if (enrollmentId == null || academicManager == null) {
            return 0.0;
        }
        String targetId = enrollmentId.trim();
        if (targetId.isEmpty()) {
            return 0.0;
        }

        double gpa = academicManager.calculateGPA(targetId);
        return gpa * 25.0;
    }


    public ArrayList<Student> getRankedStudents() {
        ArrayList<Student> rankedList = new ArrayList<>(studentManager.getAllStudents());

        for (int i = 0; i < rankedList.size() - 1; i++) {
            for (int j = 0; j < rankedList.size() - i - 1; j++) {
                double avg1 = getStudentAverage(rankedList.get(j).getEnrollmentId());
                double avg2 = getStudentAverage(rankedList.get(j + 1).getEnrollmentId());

                if (avg1 < avg2) {
                    Student temp = rankedList.get(j);
                    rankedList.set(j, rankedList.get(j + 1));
                    rankedList.set(j + 1, temp);
                }
            }
        }
        return rankedList;
    }

    public String generateStudentReport(String enrollmentId) {
        Student student = findStudentById(enrollmentId);
        if (student == null) {
            return "No student found with Enrollment ID: " + enrollmentId;
        }

        double avgMarks = getStudentAverage(enrollmentId);
        String report = "========================================\n";
        report += "       STUDENT PERFORMANCE REPORT       \n";
        report += "========================================\n";
        report += "Enrollment ID : " + student.getEnrollmentId() + "\n";
        report += "Student Name  : " + resolveStudentName(student) + "\n";
        report += "Average Score : " + String.format("%.1f%%", avgMarks) + "\n";
        report += "----------------------------------------\n";
        report += "ATTENDANCE SUMMARY:\n";

        boolean hasAttendance = false;
        String targetId = student.getEnrollmentId().trim();
        for (Attendance a : attendanceManager.getAllRecords()) {
            if (a.getEnrollmentId() != null && a.getEnrollmentId().trim().equalsIgnoreCase(targetId)) {
                hasAttendance = true;
                report += "- " + a.getCourseName() + ": "
                        + a.getAttendedClasses() + "/" + a.getTotalClasses()
                        + " (" + String.format("%.1f%%", a.getAttendancePercentage()) + ") - "
                        + a.getAlertStatus() + "\n";
            }
        }

        if (!hasAttendance) {
            report += "No attendance records found.\n";
        }

        report += "========================================\n";
        return report;
    }

    public String generateClassSummary() {
        ArrayList<Student> ranked = getRankedStudents();
        ArrayList<Attendance> shortages = attendanceManager.getShortageRecords();

        String summary = "========================================\n";
        summary += "         CLASS SUMMARY REPORT           \n";
        summary += "========================================\n";
        summary += "Total Students : " + ranked.size() + "\n";

        if (!ranked.isEmpty()) {
            Student top = ranked.get(0);
            double topAvg = getStudentAverage(top.getEnrollmentId());
            summary += "Top Performer  : " + resolveStudentName(top) + " (" + String.format("%.1f%%", topAvg) + ")\n";
        }

        summary += "Shortage Alerts: " + shortages.size() + " course record(s) below 75%\n";
        summary += "----------------------------------------\n";

        for (Attendance a : shortages) {
            summary += "- " + a.getStudentName() + " (" + a.getEnrollmentId() + ") | "
                    + a.getCourseName() + ": "
                    + String.format("%.1f%%", a.getAttendancePercentage()) + "\n";
        }

        summary += "========================================\n";
        return summary;
    }
}
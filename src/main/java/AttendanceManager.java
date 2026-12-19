//ahsan

import java.io.*;
import java.util.ArrayList;

public class AttendanceManager {
    private ArrayList<Attendance> records;
    private String attendanceFile = "attendance.txt";

    public AttendanceManager() {
        records = new ArrayList<>();
        loadFromFile();
    }
    
    public Attendance findRecord(String enrollmentId, String courseName) {
        if (enrollmentId == null || courseName == null) {
            return null;
        }
        String targetId = enrollmentId.trim();
        String targetCourse = courseName.trim();

        for (Attendance a : records) {
            if (a.getEnrollmentId().equalsIgnoreCase(targetId) && a.getCourseName().equalsIgnoreCase(targetCourse)) {
                return a;
            }
        }
        return null;
    }
    
    public void addAttendance(Attendance record) {
        if (record == null) {
            throw new IllegalArgumentException("Attendance record cannot be null.");
        }
        if (findRecord(record.getEnrollmentId(), record.getCourseName()) != null) {
            throw new IllegalArgumentException("Record already exists for this student and course. Click the row and use Update.");
        }
        records.add(record);
        saveToFile();
    }

    public void updateAttendance(String enrollmentId, String studentName, String courseName, int totalClasses, int attendedClasses) {
        Attendance existing = findRecord(enrollmentId, courseName);
        if (existing == null) {
            throw new IllegalArgumentException("Select an existing record from the table to update.");
        }
        existing.setStudentName(studentName);
        existing.setAttendanceCounts(totalClasses, attendedClasses);
        saveToFile();
    }

    public ArrayList<Attendance> searchRecords(String keyword) {
        ArrayList<Attendance> results = new ArrayList<>();
        String key = (keyword == null) ? "" : keyword.trim().toLowerCase();

        for (Attendance a : records) {
            if (a.getEnrollmentId().toLowerCase().contains(key) || a.getStudentName().toLowerCase().contains(key) || a.getCourseName().toLowerCase().contains(key)) {
                results.add(a);
            }
        }
        return results;
    }

    public ArrayList<Attendance> getShortageRecords() {
        ArrayList<Attendance> shortages = new ArrayList<>();
        for (Attendance a : records) {
            if (a.isShortage()) {
                shortages.add(a);
            }
        }
        return shortages;
    }

    public ArrayList<Attendance> getAllRecords() {
        return records;
    }

    //hamid latif: file handling
    
    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(attendanceFile))) {
            for (Attendance a : records) {
                String line = a.getEnrollmentId() + "|" + a.getStudentName() + "|" + a.getCourseName() + "|" + a.getTotalClasses() + "|" + a.getAttendedClasses();
                writer.println(line);
            }
        } 
        catch (IOException e) {
            System.out.println("Error saving attendance!");
        }
    }

    public void loadFromFile() {
        records.clear();
        File file = new File(attendanceFile);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length < 5) {
                    continue;
                }

                String enrollmentId = parts[0].trim();
                String studentName = parts[1].trim();
                String courseName = parts[2].trim();
                int totalClasses = Integer.parseInt(parts[3].trim());
                int attendedClasses = Integer.parseInt(parts[4].trim());

                Attendance record = new Attendance(enrollmentId, studentName, courseName, totalClasses, attendedClasses);
                records.add(record);
            }
        } 
        catch (IOException | IllegalArgumentException e) {
            System.out.println("Error reading attendance file");
        }
    }
}

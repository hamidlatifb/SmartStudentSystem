//bk

import java.util.ArrayList;
import java.io.*;

public class StudentManager {
    private ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
        readStudentFile();
    }

    public Student findById(String enrollmentId) {
        if (enrollmentId == null) {
            return null;
        }
        String target = enrollmentId.trim();
        for (Student s : students) {
            if (s.getEnrollmentId() != null && s.getEnrollmentId().equalsIgnoreCase(target)) {
                return s;
            }
        }
        return null;
    }

    public void registerStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (findById(student.getEnrollmentId()) != null) {
            throw new IllegalArgumentException("Enrollment ID already registered.");
        }
        students.add(student);
        saveToStudentFile();
    }

    public void updateStudent(String enrollmentId, String fullName, String department, String semester, String email, String contactNo) {
        Student existing = findById(enrollmentId);
        if (existing == null) {
            throw new IllegalArgumentException("Select a valid student from the table to update.");
        }
        existing.setFullName(fullName);
        existing.setDepartment(department);
        existing.setSemester(semester);
        existing.setEmail(email);
        existing.setContactNo(contactNo);
        saveToStudentFile();
    }

    public void deleteStudent(String enrollmentId) {
        Student existing = findById(enrollmentId);
        if (existing == null) {
            throw new IllegalArgumentException("Write the enrollment of the student you want to delete.");
        }
        students.remove(existing);
        saveToStudentFile();
    }   

    public ArrayList<Student> searchStudents(String keyword) {
        ArrayList<Student> results = new ArrayList<>();
        if (keyword == null) {
            return results;
        }
        String key = keyword.trim().toLowerCase();
        for (Student s : students) {
            boolean idMatch = s.getEnrollmentId() != null && s.getEnrollmentId().toLowerCase().contains(key);
            boolean nameMatch = s.getFullName() != null && s.getFullName().toLowerCase().contains(key);
            if (idMatch || nameMatch) {
                results.add(s);
            }
        }
        return results;
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }
    
    //Hamid:
    //file handling 
    
    String fileName = "students.txt";

    public void saveToStudentFile() {
        try (PrintWriter writer = new PrintWriter(fileName)) {
            for (Student s : students) {
                writer.println(
                    s.getEnrollmentId() + "|" +
                    s.getFullName() + "|" +
                    s.getDepartment() + "|" +
                    s.getSemester() + "|" +
                    s.getEmail() + "|" +
                    s.getContactNo()
                );
            }
        } catch (IOException e) {
            System.out.println("ERROR: Can't save student's records");
        } catch (Exception e) {
            System.out.println("Something went wrong!");
        }
    }
    
    public void readStudentFile() {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }

        students.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }
                String[] parts = line.split("\\|", -1);
                    if (parts.length == 6) {
                        Student s = new Student(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]);
                        students.add(s);
                    }
                }
        } 
        catch (IOException e) {
            System.out.println("ERROR: Can't read student's records");
        } 
        catch (Exception e) {
            System.out.println("Something went wrong!");
        }
    }
}
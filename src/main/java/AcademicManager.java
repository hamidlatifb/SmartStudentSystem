// -Hamid

import java.io.*;
import java.util.ArrayList;

public class AcademicManager {
    ArrayList<Course> courses = new ArrayList<>();
    ArrayList<Assessment> assessments = new ArrayList<>();
    StudentManager studentManager;
    String courseFile = "courses.txt";
    String assessmentFile = "assessments.txt";
    
    public AcademicManager() {
        this.studentManager = new StudentManager();
        readCourseFile();
        readAssessmentFile();
    }

    public boolean courseExists(String courseCode) { // helper function
        if (courseCode == null) {
            return false;
        }
        String target = courseCode.trim();
        for (Course c : courses) {
            if (c.getCourseCode() != null && c.getCourseCode().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }
    
    public void addCourse(Course course){
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null.");
        }
        if (courseExists(course.getCourseCode())) {
            throw new IllegalArgumentException("Course code already exists.");
        }
        courses.add(course);
        saveToCourseFile();
    }
    
    public void addAssessment(Assessment assessment) {
        if (assessment == null) {
            throw new IllegalArgumentException("Assessment cannot be null.");
        }
        if (studentManager.findById(assessment.getEnrollmentId()) == null) {
            throw new IllegalArgumentException("Student enrollment ID not found.");
        }
        if (!courseExists(assessment.getCourseCode())) {
            throw new IllegalArgumentException("Course code not found.");
        }
        assessments.add(assessment);
        saveToAssessmentFile();
    }
    
    public double getCourseTotalMarks(String enrollmentId, String courseCode){
        if (enrollmentId == null || courseCode == null) {
            return 0.0;
        }

        double total = 0.0;
        String targetStudent = enrollmentId.trim();
        String targetCourse = courseCode.trim();

        for (Assessment a : assessments) {
            if (a.getEnrollmentId().equalsIgnoreCase(targetStudent) && a.getCourseCode().equalsIgnoreCase(targetCourse)) {
                total += a.getObtainedMarks();
            }
        }

        return Math.min(total, 100.0);
    }
    
    public double getGradePoint(double totalMarks) {
        if (totalMarks >= 85.0) {
            return 4.00;
        } else if (totalMarks >= 80.0) {
            return 3.67;
        } else if (totalMarks >= 75.0) {
            return 3.33;
        } else if (totalMarks >= 71.0) {
            return 3.00;
        } else if (totalMarks >= 68.0) {
            return 2.67;
        } else if (totalMarks >= 64.0) {
            return 2.33;
        } else if (totalMarks >= 60.0) {
            return 2.00;
        } else if (totalMarks >= 57.0) {
            return 1.67;
        } else if (totalMarks >= 53.0) {
            return 1.33;
        } else if (totalMarks >= 50.0) {
            return 1.00;
        } else {
            return 0.00;
        }
    }

    public String getLetterGrade(double totalMarks) {
        if (totalMarks >= 85.0) {
            return "A";
        } else if (totalMarks >= 80.0) {
            return "A-";
        } else if (totalMarks >= 75.0) {
            return "B+";
        } else if (totalMarks >= 71.0) {
            return "B";
        } else if (totalMarks >= 68.0) {
            return "B-";
        } else if (totalMarks >= 64.0) {
            return "C+";
        } else if (totalMarks >= 60.0) {
            return "C";
        } else if (totalMarks >= 57.0) {
            return "C-";
        } else if (totalMarks >= 53.0) {
            return "D+";
        } else if (totalMarks >= 50.0) {
            return "D";
        } else {
            return "F";
        }
    }
    
    public double calculateGPA(String enrollmentId) {
        if (enrollmentId == null) {
            return 0.0;
        }

        String targetStudent = enrollmentId.trim();
        double weightedPoints = 0.0;
        int totalCredits = 0;

        for (Course course : courses) {
            int credits = course.getIntCreditHours();
            if (credits <= 0) {
                continue;
            }

            boolean hasMarks = false;
            for (Assessment a : assessments) {
                if (a.getEnrollmentId().equalsIgnoreCase(targetStudent) && a.getCourseCode().equalsIgnoreCase(course.getCourseCode())) {
                    hasMarks = true;
                    break;
                }
            }

            if (hasMarks) {
                double totalMarks = getCourseTotalMarks(targetStudent, course.getCourseCode());
                double gp = getGradePoint(totalMarks);
                weightedPoints += gp * credits;
                totalCredits += credits;
            }
        }

        if (totalCredits > 0) {
            return weightedPoints / totalCredits;
        } 
        else {
            return 0.0;
        }    
    }
    
    public boolean deleteCourse(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            return false;
        }

        String target = courseCode.trim();
        boolean removed = false;

        for (int i = courses.size() - 1; i >= 0; i--) {
            Course c = courses.get(i);
            if (c.getCourseCode() != null && c.getCourseCode().equalsIgnoreCase(target)) {
                courses.remove(i);
                removed = true;
            }
        }

        if (removed) {
            for (int i = assessments.size() - 1; i >= 0; i--) {
                Assessment a = assessments.get(i);
                if (a.getCourseCode() != null && a.getCourseCode().equalsIgnoreCase(target)) {
                    assessments.remove(i);
                }
            }
            saveToCourseFile();
            saveToAssessmentFile();
        }

        return removed;
    }
    
    public boolean deleteAssessment(String enrollmentId, String courseCode, String assessmentType) {
        if (enrollmentId == null || courseCode == null || assessmentType == null) {
            return false;
        }

        String id = enrollmentId.trim();
        String code = courseCode.trim();
        String type = assessmentType.trim();
        boolean removed = false;

        for (int i = assessments.size() - 1; i >= 0; i--) {
            Assessment a = assessments.get(i);
            if (a.getEnrollmentId().equalsIgnoreCase(id)
                    && a.getCourseCode().equalsIgnoreCase(code)
                    && a.getAssessmentType().equalsIgnoreCase(type)) {
                assessments.remove(i);
                removed = true;
            }
        }

        if (removed) {
            saveToAssessmentFile();
        }
        return removed;
    }
    
    
    public void saveToCourseFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(courseFile))) {
            for (Course c : courses) {
                String line = c.getCourseCode() + "|" + c.getCourseTitle() + "|" + c.getCreditHours();
                writer.println(line);
            }
        }
        catch (IOException e) {
            System.out.println("Error saving courses: " + e.getMessage());
        }
    }
    
    public void readCourseFile() {
        courses.clear();
        File file = new File(courseFile);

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
                if (parts.length < 3) {
                    continue;
                }

                String courseCode = parts[0].trim();
                String courseTitle = parts[1].trim();
                String creditHours = parts[2].trim();

                Course course = new Course(courseCode, courseTitle, creditHours);
                courses.add(course);
            }
        } 
        catch (IOException | IllegalArgumentException e) {
            System.out.println("Error reading courses: " + e.getMessage());
        }
    }

    
    
    public void saveToAssessmentFile(){
        try (PrintWriter writer = new PrintWriter(new FileWriter(assessmentFile))) {
            for (Assessment a : assessments) {
                String line = a.getEnrollmentId() + "|"  + a.getCourseCode() + "|" + a.getAssessmentType() + "|" + a.getTitle() + "|" + a.getObtainedMarks();
                writer.println(line);
            }
        } 
        catch (IOException e) {
            System.out.println("Error saving assessments: " + e.getMessage());
        }
    }
    
    public void readAssessmentFile(){
        assessments.clear();
        File file = new File(assessmentFile);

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
                String courseCode = parts[1].trim();
                String type = parts[2].trim();
                String title = parts[3].trim();
                double obtainedMarks = Double.parseDouble(parts[4].trim());

                Assessment assessment = null;
                if (type.equalsIgnoreCase("Quiz")) {
                    assessment = new Quiz(enrollmentId, courseCode, title, obtainedMarks);
                } else if (type.equalsIgnoreCase("Assignment")) {
                    assessment = new Assignment(enrollmentId, courseCode, title, obtainedMarks);
                } else if (type.equalsIgnoreCase("Mid Term") || type.equalsIgnoreCase("Midterm")) {
                    assessment = new Midterm(enrollmentId, courseCode, title, obtainedMarks);
                } else if (type.equalsIgnoreCase("Final")) {
                    assessment = new Final(enrollmentId, courseCode, title, obtainedMarks);
                }

                if (assessment != null) {
                    assessments.add(assessment);
                }
            }
        } 
        catch (IOException | NumberFormatException e) {
            System.out.println("Error reading assessments: " + e.getMessage());
        }
    }
}

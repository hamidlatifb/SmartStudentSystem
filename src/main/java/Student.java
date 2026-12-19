//bk

public class Student extends Person {
    private String enrollmentId;
    private String department;
    private String semester;

    public Student(String enrollmentId, String fullName, String department, String semester, String email, String contactNo) {
        super(fullName, email, contactNo);
        setEnrollmentId(enrollmentId);
        setDepartment(department);
        setSemester(semester);
    }
    
    public String getEnrollmentId(){
        return enrollmentId;
    }

    public void setEnrollmentId(String enrollmentId) {
        if(enrollmentId == null || enrollmentId.trim().isEmpty()){
            throw new IllegalArgumentException("Enrollment cannot be empty."); 
        }
        this.enrollmentId=enrollmentId.trim();
    }
    
    public String getDepartment(){
        return department;
    }
    
    public void setDepartment(String department) {
        if (department == null || department.isEmpty() || department.equals("Select Department")) {
            throw new IllegalArgumentException("Please select a department.");
        }
        this.department = department;
    }
    
    public String getSemester(){
        return semester;
    }
    
    public void setSemester(String semester) {
        if (semester == null || semester.isEmpty() || semester.equals("Select Semester")) {
            throw new IllegalArgumentException("Please select a semester.");
        }
        this.semester = semester;
    }
    
    
    public String getProfileSummary(){ // check
        return enrollmentId + " - " + getFullName() + " | " + department + " (sem" + semester + ") ";
    }
}

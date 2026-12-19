//hamid

public abstract class Assessment {
    private String enrollmentId;
    private String courseCode;
    private String title;
    private double totalMarks;
    private double obtainedMarks;

    public Assessment(String enrollmentId, String courseCode, String title, double totalMarks, double obtainedMarks) {
        setEnrollmentId(enrollmentId);
        setCourseCode(courseCode);
        setTitle(title);
        setTotalMarks(totalMarks);
        setObtainedMarks(obtainedMarks);
    }
    
    public String getEnrollmentId(){
        return enrollmentId;
    }
    public String getCourseCode(){
        return courseCode;
    }
    public String getTitle(){
        return title;
    }
    public double getTotalMarks(){
        return totalMarks;
    }
    public double getObtainedMarks(){
        return obtainedMarks;
    }
    
    public void setEnrollmentId(String enrollmentId){
        if(enrollmentId == null || enrollmentId.trim().isEmpty()){
            throw new IllegalArgumentException("Enrollment cannot be empty."); 
        }
        this.enrollmentId=enrollmentId.trim();
    }
    
    public void setCourseCode(String courseCode){
        if(courseCode == null || courseCode.trim().isEmpty()){
            throw new IllegalArgumentException("Course Code cannot be empty."); 
        }
        this.courseCode=courseCode.trim();
    }
    
    public void setTitle(String title){
        if(title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("This field cannot be empty."); 
        }
        this.title = title.trim();
    }
    
    public void setTotalMarks(double totalMarks){
        if(totalMarks <= 0){
            throw new IllegalArgumentException("Total marks must be greater than ZERO."); 
        }
        this.totalMarks = totalMarks;
    }
    
    public void setObtainedMarks(double obtainedMarks){
        if(obtainedMarks < 0){
            throw new IllegalArgumentException("Obtained marks cannot be less than ZERO"); 
        }
        else if(obtainedMarks > totalMarks){
            throw new IllegalArgumentException("Obtained marks cannot be greater than Total marks"); 
        }
        else{
            this.obtainedMarks = obtainedMarks;
        }
    }
    
    public abstract String getAssessmentType();
    
}
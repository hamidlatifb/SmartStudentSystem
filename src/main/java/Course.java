//Hamid

public class Course {
    private String courseCode;
    private String courseTitle;
    private String creditHours;
    
    public Course(String courseCode, String courseTitle, String creditHours) {
        setCourseCode(courseCode);
        setCourseTitle(courseTitle);
        setCreditHours(creditHours);
    }
    
    public String getCourseCode(){
        return courseCode;
    }
    public String getCourseTitle(){
        return courseTitle;
    }
    public String getCreditHours(){
        return creditHours;
    }
    
    public void setCourseCode(String courseCode){
        if(courseCode == null || courseCode.trim().isEmpty()){
            throw new IllegalArgumentException("Course Code cannot be empty.");
        }
        this.courseCode = courseCode.trim();
    }
    public void setCourseTitle(String courseTitle){
        if(courseTitle == null || courseTitle.trim().isEmpty()){
            throw new IllegalArgumentException("Course Title cannot be empty.");
        }
        this.courseTitle = courseTitle.trim();
    }
    public void setCreditHours(String creditHours){
        if(creditHours == null || creditHours.trim().isEmpty() || creditHours.equals("Select Credit Hours")){ // dropmenu for credit hours
            throw new IllegalArgumentException("Credit Hours cannot be empty.");                           // options: 0, 1, 2, 4, 5, 6
        }
        this.creditHours = creditHours.trim();
    }
    
    public int getIntCreditHours() { // credit hours converter for calculation - hamid
        return Integer.parseInt(creditHours);
    }
}
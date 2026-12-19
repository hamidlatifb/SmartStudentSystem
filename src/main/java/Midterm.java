//hamid

public class Midterm extends Assessment{
    public Midterm(String enrollmentId, String courseCode, String title, double obtainedMarks){
        super(enrollmentId, courseCode, title, 20, obtainedMarks);
    }
    
    @Override
    public String getAssessmentType(){
        return "Mid Term";
    }
}

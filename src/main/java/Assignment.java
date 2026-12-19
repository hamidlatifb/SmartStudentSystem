//hamid

public class Assignment extends Assessment {
    public Assignment(String enrollmentId, String courseCode, String title, double obtainedMarks){
        super(enrollmentId, courseCode, title, 20, obtainedMarks);
    }
    @Override
    public String getAssessmentType(){
        return "Assignment";
    }
}
//hamid

public class Final extends Assessment{
    public Final(String enrollmentId, String courseCode, String title, double obtainedMarks){
        super(enrollmentId, courseCode, title, 50, obtainedMarks);
    }
    
    @Override
    public String getAssessmentType(){
        return "Final";
    }
}

public class Quiz extends Assessment {
    public Quiz(String enrollmentId, String courseCode, String title, double obtainedMarks){
        super(enrollmentId, courseCode, title, 10, obtainedMarks);
    }
    @Override
    public String getAssessmentType(){
        return "Quiz";
    }
}
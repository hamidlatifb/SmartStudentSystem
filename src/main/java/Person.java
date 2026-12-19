//bk

public class Person {
    private String fullName;
    private String email;
    private String contactNo;
    
    public Person(String fullName, String email, String contactNo){
        setFullName(fullName);
        setEmail(email);
        this.contactNo=contactNo;
    }
    
    public String getFullName(){
        return fullName;
    }
    
    public void setFullName(String fullName){
        if(fullName == null || fullName.trim().isEmpty()){
            throw new IllegalArgumentException("Full Name cannot be empty.");
        }
        this.fullName=fullName.trim();
    }
    
    public String getEmail(){
        return email;
    }
    
    public void setEmail(String email){
        if(email == null || email.trim().isEmpty()){
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        else if(!email.contains("@")){
            throw new IllegalArgumentException("Enter a valid Email");
        }
        else{
            this.email=email.trim();
        }
    }
    
    public String getContactNo(){
        return contactNo;
    }
    
    public void setContactNo(String contactNo){
        this.contactNo=contactNo;
    }
    
    public String getProfileSummary(){  //check
        return fullName + " (" + email + ") ";
    }
}
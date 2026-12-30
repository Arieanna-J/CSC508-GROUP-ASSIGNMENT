public class Nurse
{
    // status: available/on leave
    String nurseName, status;
    int nurseID;
    
    @Override
    public String toString() {
        return "Nurse object created successfully!";
    }
    
    public Nurse(){
        nurseName = null;
        status = null;
        nurseID = 0;
    }
    
    public Nurse(String nurseName, String status, int nurseID){
        this.nurseName = nurseName;
        this.status = status;
        this.nurseID = nurseID;
    }
    
    public void setNurseName (String nurseName){
        this.nurseName = nurseName.toUpperCase();
    }
    
    public void setStatus (String status){
        this.status = status.toUpperCase();
    }
}

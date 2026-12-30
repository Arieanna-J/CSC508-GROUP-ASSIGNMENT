public class Doctor
{
    // status: available/on leave
    String doctorName, status;
    int doctorID;
    
    @Override
    public String toString() {
        return "Doctor object created successfully!";
    }
    
    public Doctor(){
        doctorName = null;
        status = null;
        doctorID = 0;
    }
    
    public Doctor(String doctorName, String status, int doctorID){
        this.doctorName = doctorName;
        this.status = status;
        this.doctorID = doctorID;
    }
    
    public void setDoctorName (String doctorName){
        this.doctorName = doctorName.toUpperCase();
    }
    
    public void setStatus (String status){
        this.status = status.toUpperCase();
    }
}

public class Patient
{
    // status: blue - adult
    //       : white - child
    String patientName, status, illness, medication, appointmentDate, doctorName;
    int patientID, age;
    
    @Override
    public String toString() {
        return "Patient object created successfully!";
    }
    
    public Patient(){
        patientName = null;
        status = null;
        illness = null;
        medication = null;
        appointmentDate = null;
        doctorName = null;
        patientID = 0;
        age = 0;
    }
    
    public Patient(String patientName, String status, String illness, String medication, String appointmentDate, String doctorName, int patientID, int age){
        this.patientName = patientName;
        this.status = status;
        this.illness = illness;
        this.medication = medication;
        this.appointmentDate = appointmentDate;
        this.doctorName = doctorName;
        this.patientID = patientID;
        this.age = age;
    }
    
    public void setPatientName (String patientName){
        this.patientName = patientName.toUpperCase();
    }
    
    public void setStatus (String status){
        this.status = status.toUpperCase();
    }
    
    public void setIllness (String illness){
        this.illness = illness.toUpperCase();
    }
    
    public void setMedication (String medication){
        this.medication = medication.toUpperCase();
    }
    
    public void setAppointmentDate (String appointmentDate){
        this.appointmentDate = appointmentDate.toUpperCase();
    }
    
    public void setDoctorName (String doctorName){
        this.doctorName = doctorName.toUpperCase();
    }
    
    public void setAge (int age){
        this.age = age;
    }
}
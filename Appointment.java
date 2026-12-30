public class Appointment
{
    String appointmentDate, patientName, doctorName, illness, consultationNotes;
    int appointmentID, patientID, doctorID;
    
    @Override
    public String toString() {
        return "Appointment object created successfully!";
    }
    
    public Appointment(){
        appointmentDate = null;
        patientName = null;
        doctorName = null;
        illness = null;
        consultationNotes = null;
        appointmentID = 0;
        patientID = 0; 
        doctorID = 0;
    }
    
    public Appointment(String appointmentDate, String patientName, String doctorName, String illness, String consultationNotes, int appointmentID, int patientID, int doctorID){
        this.appointmentDate = appointmentDate;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.illness = illness;
        this.consultationNotes = consultationNotes;
        this.appointmentID = appointmentID;
        this.patientID = patientID;
        this.doctorID = doctorID;
    }
    
    public void setAppointmentDate (String appointmentDate){
        this.appointmentDate = appointmentDate;
    }
    
    public void setPatientName (String patientName){
        this.patientName = patientName.toUpperCase();
    }
    
    public void setDoctorName (String doctorName){
        this.doctorName = doctorName.toUpperCase();
    }
    
    public void setIllness (String illness){
        this.illness = illness.toUpperCase();
    }
    
    public void setConsultationNotes (String consultationNotes){
        this.consultationNotes = consultationNotes.toUpperCase();
    }
}

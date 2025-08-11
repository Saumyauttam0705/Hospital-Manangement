public class appointment {

    public appointment(Patient patient1, Doctor doctor1, String date1) {
    }
    private Patient patient;
    private Doctor doctor;
    private String date;

    public void Appointment(Patient patient, Doctor doctor, String date){
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
    }
    public String toString(){
        return "Appointment: [Patient: " + patient + "Doctor: " + doctor + "Date: " + date + "]";
    }
}

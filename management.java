import java.util.*;
public class management {
    private static ArrayList<Patient> patients = new ArrayList<>();
    private static ArrayList<Doctor> doctors = new ArrayList<>();
    private static ArrayList<appointment> appointments = new ArrayList<>();
    private static Iterable<appointment> appointment;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice; 
        do { 
          System.out.println("Hospital Management System");
        System.out.println("1. Add Patient");
        System.out.println("2. Add Doctor");
        System.out.println("3. Schedule Appointment");
        System.out.println("4. View Patients");
        System.out.println("5. View Doctors");
        System.out.println("6.View Appointments");
        System.out.println("0. Exit");

        System.out.println("Enter your choice");
        choice = sc.nextInt();

        switch(choice){
            case 1 :
                addPatient(sc);
                break;
            case 2 :
                addDoctor(sc);
                break;
            case 3 :
                scheduleAppointment(sc);
                break;
            case 4 :
                viewPatients();
                break;
            case 5 :
                viewDoctors();
                break;
            case 6 :
                viewAppointments();
                break;
            case 0 :
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choicce. Please try again.");
        }
        }while(choice != 0);  
    }
    private static void addPatient(Scanner sc){
        System.out.println("Enter Patient Name: ");
        String name = sc.next();
        System.out.println("Enter Patient age: ");
        int age = sc.nextInt();
        System.out.println("Enter Patient Gender: ");
        String gender = sc.next();

        Patient patient = new Patient(name, gender, age);
        patients.add(patient);
        System.out.println("Patient added successfully");
    }
    private static void addDoctor(Scanner sc){
        System.out.println("Enter Doctor Name: ");
        String name = sc.next();
        System.out.println("Enter Doctor Speciality: ");
        String speciality = sc.next();

        Doctor doctor = new Doctor(name, speciality);
        doctors.add(doctor);
        System.out.println("Doctor added successfully");
    }
    private static void scheduleAppointment(Scanner sc){
        System.out.println("Enter Patient ID: ");
        int patientId = sc.nextInt();
        System.out.println("Enter Doctor ID: ");
        int doctorId = sc.nextInt();
        System.out.println("Enter Appointment Date(YYYY-MM-DD): ");
        String date = sc.next();

        Patient patient = findPatientById(patientId);
        Doctor doctor = findDoctorByDoctorId(doctorId);

        if(patient != null && doctor != null){
            appointment appointments = new appointment(patient, doctor, date);
            System.out.println("Appointment Scheduled Succesfully!");
        }
        else{
            System.out.println("Invalid Patient ID or Doctor ID.");
        }
    }
    private static void viewPatients(){
        System.out.println("List of Patient:");
        for(Patient patient : patients){
            System.out.println(patient);
        }
    }
    private static void viewDoctors(){
        System.out.println("List of Doctors:");
        for(Doctor doctor : doctors){
            System.out.println(doctor);
        }
    }
    private static void viewAppointments(){
        System.out.println("List of Appointments:");
        for(appointment appointments : appointment){
            System.out.println(appointment);
        }
    }
    private static Patient findPatientById(int id){
        for(Patient patient : patients){
            if(patient.getId() == id) return patient;
        }
        return null;
    }
    private static Doctor findDoctorByDoctorId(int id){
        for(Doctor doctor : doctors){
            if(doctor.getId() == id) return doctor;
        }
        return null;
    }
}

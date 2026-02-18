package model;

public class Appointment {

    private String patientName;
    private String doctorName;
    private String date;

    public Appointment(String patientName, String doctorName, String date) {
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.date = date;
    }

    public String getDetails() {
        return "Patient: " + patientName +
               ", Doctor: " + doctorName +
               ", Date: " + date;
    }
}

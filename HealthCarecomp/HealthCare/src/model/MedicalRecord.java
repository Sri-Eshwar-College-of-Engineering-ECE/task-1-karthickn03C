package model;

public class MedicalRecord {

    private String patientName;
    private String diagnosis;
    private String prescription;

    public MedicalRecord(String patientName, String diagnosis, String prescription) {
        this.patientName = patientName;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
    }

    public String getRecord() {
        return "Patient: " + patientName +
               ", Diagnosis: " + diagnosis +
               ", Prescription: " + prescription;
    }
}

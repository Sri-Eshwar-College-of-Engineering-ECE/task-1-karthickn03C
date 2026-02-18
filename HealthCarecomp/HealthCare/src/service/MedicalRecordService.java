package service;

import model.MedicalRecord;
import java.util.ArrayList;

public class MedicalRecordService {

    private ArrayList<MedicalRecord> records = new ArrayList<>();

    public void addRecord(String patient, String diagnosis, String prescription) {
        records.add(new MedicalRecord(patient, diagnosis, prescription));
        System.out.println("Medical Record Added Successfully");
    }

    public void viewRecords() {

        if (records.isEmpty()) {
            System.out.println("No Medical Records Found");
            return;
        }

        for (MedicalRecord r : records) {
            System.out.println(r.getRecord());
        }
    }
}

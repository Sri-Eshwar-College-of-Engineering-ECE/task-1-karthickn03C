package service;

import model.Appointment;
import java.util.ArrayList;

public class AppointmentService {

    private ArrayList<Appointment> appointments = new ArrayList<>();

    public void bookAppointment(String patient, String doctor, String date) {
        appointments.add(new Appointment(patient, doctor, date));
        System.out.println("Appointment Booked Successfully");
    }

    public void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No Appointments Found");
            return;
        }

        for (Appointment a : appointments) {
            System.out.println(a.getDetails());
        }
    }
}

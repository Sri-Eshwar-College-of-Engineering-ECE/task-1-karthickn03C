package controller;

import user.User;
import user.UserService;
import service.AppointmentService;
import service.MedicalRecordService;

import java.util.Scanner;

public class PortalController {

    private UserService userService = new UserService();
    private AppointmentService appointmentService = new AppointmentService();
    private MedicalRecordService recordService = new MedicalRecordService();

    public void start() {

        Scanner sc = new Scanner(System.in);

        // Sample users
        userService.registerUser("kavin", "1234", "patient");
        userService.registerUser("doctor1", "1111", "doctor");

        System.out.println("Enter Username:");
        String username = sc.nextLine();

        System.out.println("Enter Password:");
        String password = sc.nextLine();

        User loggedUser = userService.login(username, password);

        if (loggedUser == null) {
            System.out.println("Invalid Login");
            return;

        }

        System.out.println("Login Successful! Role: " + loggedUser.getRole());

        if (loggedUser.getRole().equals("patient")) {

            appointmentService.bookAppointment("kavin", "doctor1", "20-02-2026");
            appointmentService.viewAppointments();

        } else if (loggedUser.getRole().equals("doctor")) {

            recordService.addRecord("kavin", "Fever", "Paracetamol 500mg");
            recordService.viewRecords();
        }
        sc.close();

    }
}

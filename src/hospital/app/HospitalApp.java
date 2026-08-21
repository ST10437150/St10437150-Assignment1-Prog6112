package hospital.app;

import hospital.model.*;
import hospital.service.*;
import java.util.Scanner;

public class HospitalApp {
    private static PatientManager patientManager = new PatientManager();
    private static BedManager bedManager = new BedManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> registerPatient();
                case 2 -> searchPatient();
                case 3 -> updatePatient();
                case 4 -> deletePatient();
                case 5 -> displayAllPatients();
                case 6 -> allocateBed();
                case 7 -> releaseBed();
                case 8 -> bedManager.displayWardLayout();
                case 9 -> showReports();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid option.");
            }
        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n===== MediCare Hospital Admission System =====");
        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient");
        System.out.println("4. Delete Patient");
        System.out.println("5. Display All Patients");
        System.out.println("6. Allocate Bed");
        System.out.println("7. Release Bed");
        System.out.println("8. Display Ward Layout");
        System.out.println("9. Reports");
        System.out.println("0. Exit");
    }

    private static void registerPatient() {
        System.out.print("Patient ID: ");
        String id = scanner.nextLine();
        System.out.print("First Name: ");
        String fn = scanner.nextLine();
        System.out.print("Last Name: ");
        String ln = scanner.nextLine();
        int age = readInt("Age: ");
        System.out.print("Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Medical Condition: ");
        String condition = scanner.nextLine();
        System.out.print("Category (1-Inpatient 2-Outpatient 3-Emergency): ");
        int catChoice = readInt("");

        Patient patient;
        if (catChoice == 1) {
            if (!bedManager.hasAvailableBed()) {
                System.out.println("No beds available. Cannot register as Inpatient.");
                return;
            }
            String bed = bedManager.findFirstAvailableBed();
            patient = new Inpatient(id, fn, ln, age, gender, condition, 1, bed);
            bedManager.allocateBed(bed, id);
        } else if (catChoice == 2) {
            patient = new Patient(id, fn, ln, age, gender, condition, PatientCategory.OUTPATIENT);
        } else {
            patient = new Patient(id, fn, ln, age, gender, condition, PatientCategory.EMERGENCY);
        }

        if (patientManager.registerPatient(patient)) {
            System.out.println("Patient registered successfully.");
        } else {
            System.out.println("Error: Patient ID already exists.");
        }
    }

    private static void searchPatient() {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        Patient p = patientManager.findPatientById(id);
        if (p != null) p.displayDetails();
        else System.out.println("Patient not found.");
    }

    private static void updatePatient() {
        System.out.print("Enter Patient ID to update: ");
        String id = scanner.nextLine();
        Patient p = patientManager.findPatientById(id);
        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.print("New Medical Condition (leave blank to keep): ");
        String condition = scanner.nextLine();
        if (!condition.isBlank()) p.setMedicalCondition(condition);
        System.out.println("Patient updated.");
    }

    private static void deletePatient() {
        System.out.print("Enter Patient ID to delete: ");
        String id = scanner.nextLine();
        if (patientManager.deletePatient(id)) System.out.println("Patient deleted.");
        else System.out.println("Patient not found.");
    }

    private static void displayAllPatients() {
        for (Patient p : patientManager.getAllPatients()) {
            p.displayDetails();
            System.out.println("---");
        }
    }

    private static void allocateBed() {
        System.out.print("Bed code (e.g. B01): ");
        String bed = scanner.nextLine();
        System.out.print("Patient ID: ");
        String id = scanner.nextLine();
        if (bedManager.allocateBed(bed, id)) System.out.println("Bed allocated.");
        else System.out.println("Bed unavailable or invalid.");
    }

    private static void releaseBed() {
        System.out.print("Bed code to release: ");
        String bed = scanner.nextLine();
        if (bedManager.releaseBed(bed)) System.out.println("Bed released.");
        else System.out.println("Invalid bed or already free.");
    }

    private static void showReports() {
        System.out.println("Total registered patients: " + patientManager.getTotalPatients());
        System.out.println("Total occupied beds: " + bedManager.countOccupied());
        double occupancy = (double) bedManager.countOccupied() / bedManager.getTotalBeds() * 100;
        System.out.printf("Ward occupancy: %.2f%%\n", occupancy);
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input, try again: ");
            scanner.next();
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }
}
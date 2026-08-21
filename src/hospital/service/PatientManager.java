package hospital.service;

import hospital.model.Patient;
import java.util.ArrayList;
import java.util.Comparator;

public class PatientManager {
    private ArrayList<Patient> patients;

    public PatientManager() {
        patients = new ArrayList<>();
    }

    public boolean registerPatient(Patient patient) {
        if (findPatientById(patient.getPatientId()) != null) {
            return false;
        }
        patients.add(patient);
        return true;
    }

    public Patient findPatientById(String patientId) {
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(patientId)) return p;
        }
        return null;
    }

    public boolean deletePatient(String patientId) {
        Patient p = findPatientById(patientId);
        if (p == null) return false;
        patients.remove(p);
        return true;
    }

    public ArrayList<Patient> getAllPatients() {
        return patients;
    }

    public int getTotalPatients() {
        return patients.size();
    }

    public void sortBySurname() {
        patients.sort(Comparator.comparing(Patient::getLastName));
    }

    public void sortById() {
        patients.sort(Comparator.comparing(Patient::getPatientId));
    }
}
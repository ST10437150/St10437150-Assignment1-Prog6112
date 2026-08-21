package hospital.test;

import hospital.model.Patient;
import hospital.model.PatientCategory;
import hospital.service.PatientManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PatientManagerTest {
    private PatientManager manager;

    @BeforeEach
    public void setUp() {
        manager = new PatientManager();
    }

    @Test
    public void testRegisterPatient() {
        Patient p = new Patient("P001", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        assertTrue(manager.registerPatient(p));
        assertEquals(1, manager.getTotalPatients());
    }

    @Test
    public void testPreventDuplicateId() {
        Patient p1 = new Patient("P001", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P001", "Jane", "Smith", 25, "Female", "Cold", PatientCategory.EMERGENCY);
        manager.registerPatient(p1);
        assertFalse(manager.registerPatient(p2));
    }

    @Test
    public void testSearchPatient() {
        Patient p = new Patient("P002", "Alice", "Brown", 40, "Female", "Asthma", PatientCategory.OUTPATIENT);
        manager.registerPatient(p);
        assertNotNull(manager.findPatientById("P002"));
        assertNull(manager.findPatientById("P999"));
    }

    @Test
    public void testUpdatePatient() {
        Patient p = new Patient("P003", "Bob", "Green", 50, "Male", "Diabetes", PatientCategory.OUTPATIENT);
        manager.registerPatient(p);
        Patient found = manager.findPatientById("P003");
        found.setMedicalCondition("Hypertension");
        assertEquals("Hypertension", manager.findPatientById("P003").getMedicalCondition());
    }

    @Test
    public void testDeletePatient() {
        Patient p = new Patient("P004", "Carol", "White", 35, "Female", "Migraine", PatientCategory.OUTPATIENT);
        manager.registerPatient(p);
        assertTrue(manager.deletePatient("P004"));
        assertNull(manager.findPatientById("P004"));
    }
}
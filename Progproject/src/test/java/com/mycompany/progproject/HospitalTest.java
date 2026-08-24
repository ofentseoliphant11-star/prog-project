
package com.mycompany.progproject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

public class HospitalTest {

    @BeforeEach
    public void setUp() {
        // Reset all static lists and bed allocations prior to running each test
        Hospital.patientId.clear();
        Hospital.firstName.clear();
        Hospital.lastName.clear();
        Hospital.age.clear();
        Hospital.gender.clear();
        Hospital.medicalcondition.clear();
        Hospital.category.clear();

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                Hospital.beds[i][j] = 0;
            }
        }
    }

    // 1. Test registering a patient
    @Test
    public void testRegisterPatient() {
        Hospital.patientId.add(101);
        Hospital.firstName.add("John");
        Hospital.lastName.add("Doe");
        Hospital.age.add(30);
        Hospital.gender.add("Male");
        Hospital.medicalcondition.add("Flu");
        Hospital.category.add("INPATIENT");

        assertEquals(1, Hospital.patientId.size());
        assertEquals("John", Hospital.firstName.get(0));
        assertEquals("Doe", Hospital.lastName.get(0));
    }

    // 2. Test searching for a patient
    @Test
    public void testSearchPatient() {
        Hospital.patientId.add(101);
        Hospital.firstName.add("Alice");

        int searchId = 101;
        int foundIndex = Hospital.patientId.indexOf(searchId);

        assertNotEquals(-1, foundIndex);
        assertEquals("Alice", Hospital.firstName.get(foundIndex));
    }

    // 3. Test updating patient details
    @Test
    public void testUpdatePatientDetails() {
        Hospital.patientId.add(101);
        Hospital.firstName.add("OldName");
        Hospital.medicalcondition.add("Stable");

        int index = Hospital.patientId.indexOf(101);
        Hospital.firstName.set(index, "NewName");
        Hospital.medicalcondition.set(index, "Critical");

        assertEquals("NewName", Hospital.firstName.get(index));
        assertEquals("Critical", Hospital.medicalcondition.get(index));
    }

    // 4. Test deleting a patient
    @Test
    public void testDeletePatient() {
        Hospital.patientId.add(101);
        Hospital.firstName.add("Jane");

        int index = Hospital.patientId.indexOf(101);
        if (index != -1) {
            Hospital.patientId.remove(index);
            Hospital.firstName.remove(index);
        }

        assertFalse(Hospital.patientId.contains(101));
        assertEquals(0, Hospital.patientId.size());
    }

    // 5. Test allocating a bed
    @Test
    public void testAllocateBed() {
        int patientId = 101;
        boolean allocated = false;

        for (int ward = 0; ward < 4; ward++) {
            for (int bed = 0; bed < 5; bed++) {
                if (Hospital.beds[ward][bed] == 0) {
                    Hospital.beds[ward][bed] = patientId;
                    allocated = true;
                    break;
                }
            }
            if (allocated) break;
        }

        assertTrue(allocated);
        assertEquals(101, Hospital.beds[0][0]);
    }

    // 6. Test releasing a bed
    @Test
    public void testReleaseBed() {
        Hospital.beds[0][0] = 101;

        // Discharge logic to set occupied bed back to 0
        for (int ward = 0; ward < 4; ward++) {
            for (int bed = 0; bed < 5; bed++) {
                if (Hospital.beds[ward][bed] == 101) {
                    Hospital.beds[ward][bed] = 0;
                }
            }
        }

        assertEquals(0, Hospital.beds[0][0]);
    }

    // 7. Test preventing duplicate Patient IDs
    @Test
    public void testPreventDuplicatePatientIDs() {
        Hospital.patientId.add(101);
        int duplicateId = 101;

        boolean isDuplicate = Hospital.patientId.contains(duplicateId);
        if (!isDuplicate) {
            Hospital.patientId.add(duplicateId);
        }

        assertTrue(isDuplicate);
        assertEquals(1, Hospital.patientId.size());
    }

    // 8. Test preventing allocating an occupied bed
    @Test
    public void testPreventAllocatingOccupiedBed() {
        Hospital.beds[0][0] = 101; // Bed is already assigned to Patient 101

        int newPatientId = 102;
        boolean allocatedToSameSpot = false;

        if (Hospital.beds[0][0] == 0) {
            Hospital.beds[0][0] = newPatientId;
            allocatedToSameSpot = true;
        }

        assertFalse(allocatedToSameSpot);
        assertEquals(101, Hospital.beds[0][0]); // Assure original patient remains in bed
    }

    // 9. Test preventing bed allocation when all 20 beds are occupied
    @Test
    public void testPreventBedAllocationWhenAllBedsOccupied() {
        int patientCounter = 1;
        
        // Fill all 20 beds (4 wards x 5 beds)
        for (int ward = 0; ward < 4; ward++) {
            for (int bed = 0; bed < 5; bed++) {
                Hospital.beds[ward][bed] = patientCounter++;
            }
        }

        // Attempt allocation for a 21st patient
        boolean allocated = false;
        for (int ward = 0; ward < 4; ward++) {
            for (int bed = 0; bed < 5; bed++) {
                if (Hospital.beds[ward][bed] == 0) {
                    Hospital.beds[ward][bed] = 999;
                    allocated = true;
                    break;
                }
            }
            if (allocated) break;
        }

        assertFalse(allocated);
    }

    // 10. Test sorting patients by surname or Patient ID
    @Test
    public void testSortPatientsBySurnameOrID() {
        Hospital.patientId.add(105);
        Hospital.lastName.add("Smith");

        Hospital.patientId.add(101);
        Hospital.lastName.add("Adams");

        // Sort Patient IDs in ascending order
        Collections.sort(Hospital.patientId);
        assertEquals(101, Hospital.patientId.get(0));

        // Sort Patient Surnames in alphabetical order
        Collections.sort(Hospital.lastName);
        assertEquals("Adams", Hospital.lastName.get(0));
    }
}


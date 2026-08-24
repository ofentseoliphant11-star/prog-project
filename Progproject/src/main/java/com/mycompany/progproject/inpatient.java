
package com.mycompany.progproject;

/**
 *
 * @author Fentsey Oliphant
 */

public class inpatient extends Patient {
    private int bedNumber;
    private int wardNumber;
    
    public inpatient(int id, String firstName, String lastName, int age,
                     String gender, String medicalCondition, 
                     int bedNumber, int wardNumber) {
        super(id, firstName, lastName, age, gender, medicalCondition,PatientCategory.INPATIENT);
        this.bedNumber = bedNumber;
        this.wardNumber = wardNumber;
    }

    
    public int getBedNumber() { return bedNumber; }
    public void setBedNumber(int bedNumber) { this.bedNumber = bedNumber; }
    
    public int getWardNumber() { return wardNumber; }
    public void setWardNumber(int wardNumber) { this.wardNumber = wardNumber; }
    
    @Override
    public String displayDetails() {
        return super.displayDetails() + String.format(" | Ward: %d | Bed: %d", 
                                                      wardNumber, bedNumber);
    }
}

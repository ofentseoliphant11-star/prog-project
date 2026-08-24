/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.progproject;

import java.util.Scanner;

/**
 *
 * @author Fentsey Oliphant
 */
public class Patient {

    // --- 1. OOP BLUEPRINT FIELDS (For Feature 4 / Inheritance) ---
    private int id;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String medicalCondition;
    private PatientCategory category; // Using Enum

    // --- 2. CONSTRUCTOR ---
    public Patient(int id, String firstName, String lastName, int age, 
                   String gender, String medicalCondition, PatientCategory category) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.medicalCondition = medicalCondition;
        this.category = category;
    }

    // --- 3. GETTERS AND SETTERS ---
    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getMedicalCondition() { return medicalCondition; }
    public PatientCategory getCategory() { return category; }


    // --- 4. YOUR ORIGINAL PROCEDURAL / REGISTRATION LOGIC ---
    static Scanner scanner = new Scanner(System.in);

    public static void details() {
        if (Hospital.answer == 1) {
            System.out.println("Start with details");
        }
        
        System.out.println("Enter patient ID:");
        int patient1 = scanner.nextInt();
        scanner.nextLine();
        
        if (Hospital.patientId.contains(patient1)) {
            System.out.println("Patient is in the system.");
            return;
        }
        Hospital.patientId.add(patient1);
        
        // First name of the patient
        System.out.print("Enter First name: ");
        Hospital.firstName.add(scanner.nextLine());

        // Last name of the patient
        System.out.print("Enter Last name: ");
        Hospital.lastName.add(scanner.nextLine());

        // Age
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();  // Consume newline
        Hospital.age.add(age);

        // Gender of the patient
        System.out.print("Enter Gender: ");
        Hospital.gender.add(scanner.nextLine());
        
        System.out.print("Enter Medical condition: ");
        Hospital.medicalcondition.add(scanner.nextLine());

        // Category selection with Enum matching
        System.out.print("Are they inpatient, outpatient or emergency: ");
        String categoryAnswer = scanner.nextLine().trim();
        
        PatientCategory catEnum;
        if (categoryAnswer.equalsIgnoreCase("inpatient")) {
            catEnum = PatientCategory.INPATIENT;
        } else if (categoryAnswer.equalsIgnoreCase("outpatient")) {
            catEnum = PatientCategory.OUTPATIENT;
        } else {
            catEnum = PatientCategory.EMERGENCY;
        }

        // Add enum name to Hospital category array
        Hospital.category.add(catEnum.name());

        // Check if the patient is Inpatient
        if (catEnum == PatientCategory.INPATIENT) {
            boolean assign = false;

            // Searching through the array for an empty bed
            for (int m = 0; m < 4; m++) {
                for (int k = 0; k < 5; k++) {
                    if (Hospital.beds[m][k] == 0) {
                        // Assigning a bed to a patientId
                        Hospital.beds[m][k] = patient1;
                        System.out.println("Bed allocated: Ward " + (m + 1) + ", Bed " + (k + 1));
                        assign = true;
                        break;
                    }
                }
                if (assign) break;
            }

            if (!assign) {
                System.out.println("No empty beds available ");
            }
        }
    }

    public static void displayPatient() {
        if (Hospital.answer == 5) {
            System.out.println("Here are all the patients in the system ");
            
            if (Hospital.patientId.isEmpty()) {
                System.out.println("There are no patients stored as of yet ");
                return;
            }
            
            for (int o = 0; o < Hospital.patientId.size(); o++) {
                System.out.println("Patient: " + (o + 1));
                System.out.println("Patient Id: " + Hospital.patientId.get(o));
                System.out.println("Patient Name: " + Hospital.firstName.get(o) + " " + Hospital.lastName.get(o));
                System.out.println("Age: " + Hospital.age.get(o));
                System.out.println("Patient Gender: " + Hospital.gender.get(o));
                System.out.println("Patient condition: " + Hospital.medicalcondition.get(o));
                System.out.println("Patient Category: " + Hospital.category.get(o));
                System.out.println();
            }
        }
    }
       public String displayDetails() {
        return String.format("ID: %s | Name: %s %s | Age: %d | Gender: %s | Condition: %s | Category: %s",
                id, firstName, lastName, age, gender, medicalCondition, category);
    }


}
package com.mycompany.progproject;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * @author Fenstey
 */
public class Hospital {

    public static int answer;
    public static ArrayList<Integer> patientId = new ArrayList<>();
    public static ArrayList<String> firstName = new ArrayList<>();
    public static ArrayList<String> lastName = new ArrayList<>();
    public static ArrayList<Integer> age = new ArrayList<>();
    public static ArrayList<String> gender = new ArrayList<>();
    public static ArrayList<String> medicalcondition = new ArrayList<>();
    public static ArrayList<String> category = new ArrayList<>();

    public static int[][] beds = new int[4][5];

    public static void main(String[] args) {
        menu();
        Patient.details();
        Search.SearchPatient();
        updatingExistingPatient.Renew();
        Delete.deletePatient();
    }

    public static void menu() {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("==============Medicare Hospital System==========");
            System.out.println("*******************MAIN MENU***************************");
            System.out.println("1. Register a new patient");
            System.out.println("2. Search for a patient by ID: ");
            System.out.println("3. Update an existing patient's details");
            System.out.println("4. Delete a patient");
            System.out.println("5. Display all registered patients");
            System.out.println("6. Display Ward");
            System.out.println("7. Display report");
            System.out.print("Enter your choice: ");
            answer = scanner.nextInt();
            scanner.nextLine();
            if (answer == 1) {
                Patient.details();
            }
            if (answer == 2) {
                Search.SearchPatient();
            }
            if (answer == 3) {
               updatingExistingPatient.Renew();
            }
            if (answer == 4) {
                Delete.deletePatient();
            }
            if (answer == 5) {
                Patient.displayPatient();
            }
            if (answer == 6) {
                displayBeds();
            }
            if (answer == 7) {     
                report.detailReport();
            }
        }  while (answer > 0);
    }

    public static void displayBeds() {
        System.out.println("Hospital wards and beds");

        for (int ward = 0; ward < 4; ward++) {
            for (int bed = 0; bed < 5; bed++) {
                int patientId = Hospital.beds[ward][bed];

                if (patientId == 0) {
                    System.out.print("[Empty]\t");
                } else {
                    System.out.print("[ID: " + patientId + "]\t");
                }
            }
            System.out.println();
        }
    }
}
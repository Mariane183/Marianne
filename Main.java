import java.util.*;
import java.io.*;

public class Main {

    static ArrayList<String> appointments = new ArrayList<>();
    static final String FILE_NAME = "appointments.txt";

    public static void main(String[] args) {
        loadFile();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n ===DOCTOR APPOINTMENT SYSTEM ===");
            System.out.println("      1. Book Appointment");
            System.out.println("      2. View Appointments");
            System.out.println("      3. Update Appointment");
            System.out.println("      4. Cancel Appointment");
            System.out.println("      5. Exit");
            System.out.print("  Choose: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Numbers only!");
                continue;
            }

            switch (choice) {
                case 1: book(sc); break;
                case 2: view(); break;
                case 3: update(sc); break;
                case 4: delete(sc); break;
                case 5:
                    saveFile();
                    System.out.println(" Goodbye!");
                    return;
                default:
                    System.out.println(" Invalid choice!");
            }
        }
    }

  
    static void book(Scanner sc) {
        System.out.print("      Appointment ID: ");
        String id = sc.nextLine();

        System.out.print("      Patient Name: ");
        String patient = sc.nextLine();
        if (patient.isEmpty()) {
            System.out.println("     Patient name required!");
            return;
        }

        String doctor = chooseDoctor(sc);
        if (doctor == null) return;

        System.out.print("      Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("     Time (HH:MM): ");
        String time = sc.nextLine();

        
        for (String a : appointments) {
            String[] d = a.split("\\|");
            if (d[2].equals(doctor) && d[3].equals(date) && d[4].equals(time)) {
                System.out.println("  Doctor already booked at that time!");
                return;
            }
        }

        appointments.add(id + "|" + patient + "|" + doctor + "|" + date + "|" + time);
        saveFile();
        System.out.println("Appointment booked successfully!");
    }

   
    static void view() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }

        for (String a : appointments) {
            String[] d = a.split("\\|");
            System.out.println("\nID: " + d[0]);
            System.out.println("Patient: " + d[1]);
            System.out.println("Doctor: " + d[2]);
            System.out.println("Date: " + d[3]);
            System.out.println("Time: " + d[4]);
        }
    }

   
    static void update(Scanner sc) {
        System.out.print("Appointment ID to update: ");
        String id = sc.nextLine();

        for (int i = 0; i < appointments.size(); i++) {
            String[] data = appointments.get(i).split("\\|");

            if (data[0].equals(id)) {
                System.out.print("New Date: ");
                String newDate = sc.nextLine();

                System.out.print("New Time: ");
                String newTime = sc.nextLine();

                
                for (String a : appointments) {
                    String[] d = a.split("\\|");
                    if (d[2].equals(data[2]) &&
                        d[3].equals(newDate) &&
                        d[4].equals(newTime) &&
                        !d[0].equals(id)) {
                        System.out.println("  Time slot already booked!");
                        return;
                    }
                }

                appointments.set(i,
                        data[0] + "|" + data[1] + "|" + data[2] + "|" + newDate + "|" + newTime);
                saveFile();
                System.out.println(" Appointment updated!");
                return;
            }
        }
        System.out.println(" Appointment not found.");
    }

  
    static void delete(Scanner sc) {
        System.out.print("Appointment ID to cancel: ");
        String id = sc.nextLine();

        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).startsWith(id + "|")) {
                appointments.remove(i);
                saveFile();
                System.out.println(" Appointment cancelled!");
                return;
            }
        }
        System.out.println("Appointment not found.");
    }

    
    static String chooseDoctor(Scanner sc) {
        System.out.println("\n  Choose Doctor:");
        System.out.println("        1 - Dr. Santos (Cardiologist)");
        System.out.println("        2 - Dr. Reyes (Pediatrician)");
        System.out.println("        3 - Dr. Cruz (Dermatologist)");
        System.out.println("        4 - Dr. Lim (Neurologist)");
        System.out.println("        5 - Dr. Garcia (General Physician)");
        System.out.print("  Choice: ");

        String c = sc.nextLine();

        switch (c) {
            case "1": return "Dr. Santos - Cardiologist";
            case "2": return "Dr. Reyes - Pediatrician";
            case "3": return "Dr. Cruz - Dermatologist";
            case "4": return "Dr. Lim - Neurologist";
            case "5": return "Dr. Garcia - General Physician";
            default:
                System.out.println(" Invalid doctor choice!");
                return null;
        }
    }

   
    static void saveFile() {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME));
            for (String a : appointments) {
                pw.println(a);
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    
    static void loadFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                appointments.add(sc.nextLine());
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }
}

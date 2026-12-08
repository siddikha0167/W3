
import java.util.*;

class Patient {
    private int patientId;
    private String name;
    private int priority;

    public Patient(int patientId, String name, int priority) {
        this.patientId = patientId;
        this.name = name;
        this.priority = priority;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getPriority() {
        return priority;
    }

    public void display() {
        String status = "";

        if (priority == 1) {
            status = "Critical";
        } else if (priority == 2) {
            status = "Serious";
        } else {
            status = "Normal";
        }

        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Priority: " + status);
    }
}

public class D2T21W3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        PriorityQueue<Patient> patients =
                new PriorityQueue<>(
                        Comparator.comparingInt(Patient::getPriority)
                );

        while (true) {
            System.out.println("\n1. Add Patient");
            System.out.println("2. Process Patient");
            System.out.println("3. Display Next Patient");
            System.out.println("4. Display All Patients");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.println("1. Critical");
                    System.out.println("2. Serious");
                    System.out.println("3. Normal");
                    System.out.print("Enter Priority: ");
                    int priority = sc.nextInt();

                    if (priority >= 1 && priority <= 3) {
                        patients.offer(new Patient(id, name, priority));
                        System.out.println("Patient added successfully");
                    } else {
                        System.out.println("Invalid priority");
                    }
                    break;

                case 2:
                    if (patients.isEmpty()) {
                        System.out.println("No patients available");
                    } else {
                        Patient treated = patients.poll();
                        System.out.println("Patient Treated:");
                        treated.display();
                    }
                    break;

                case 3:
                    if (patients.isEmpty()) {
                        System.out.println("No patients available");
                    } else {
                        System.out.println("Next Patient:");
                        patients.peek().display();
                    }
                    break;

                case 4:
                    if (patients.isEmpty()) {
                        System.out.println("No patients available");
                    } else {
                        System.out.println("Patients by Priority:");

                        PriorityQueue<Patient> temp =
                                new PriorityQueue<>(patients);

                        while (!temp.isEmpty()) {
                            temp.poll().display();
                            System.out.println("----------------");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}

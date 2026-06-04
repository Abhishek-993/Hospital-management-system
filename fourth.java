import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PatientDAO patientDAO = new PatientDAO();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.next();
                    System.out.print("Enter age: ");
                    int age = scanner.nextInt();
                    System.out.print("Enter gender: ");
                    String gender = scanner.next();
                    System.out.print("Enter address: ");
                    String address = scanner.next();
                    System.out.print("Enter contact: ");
                    String contact = scanner.next();
                    Patient patient = new Patient();
                    patient.setName(name);
                    patient.setAge(age);
                    patient.setGender(gender);
                    patient.setAddress(address);
                    patient.setContact(contact);
                    patientDAO.addPatient(patient);
                    break;
                case 2:
                    System.out.println("List of patients:");
                    for (Patient p : patientDAO.getAllPatients()) {
                        System.out.println(p);
                    }
                    break;
                case 3:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}

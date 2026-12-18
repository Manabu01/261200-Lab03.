public class Main {
    public static void main(String[] args) {
        Patient wayne = new Patient(1, "Wayne", 1990, 181.5, 65, "O-", "089-789-5645");
        System.out.println(wayne.getDetails(2026));
        System.out.printf("Patient BMI: %.2f%n", wayne.getBMI());
        System.out.println("\n");

        int currentYear = 2026;
        // Test valid patient
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(patient.getDetails(2026));
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
        System.out.println("\n");

        // Test invalid patient
        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0, "C", "Lololol");
        System.out.println(invalidPt.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", invalidPt.getBMI());
        System.out.println("\n");

        // Test invalid currentYear
        currentYear = 1026;
        System.out.println(invalidPt.getDetails(currentYear));

        Patient James = new Patient();

    }
}
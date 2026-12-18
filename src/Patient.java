import java.util.Locale;

// 680610784 Poomipat Boonkong
public class Patient {
    private int id;        // patient's ID
    private String name;   // patient's full name
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms
    private String bloodGroup; // patient's blood type
    private String phoneNumber; // patient's phone number

    Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber){
        this.id = id;
        this.name = name;
        if (birthYear <= 2026) // this year is 2026
            this.birthYear = birthYear;
        else this.birthYear = 2000; // assume that default birthyear is 2000
        if (height >= 30 && height <= 250)// Thai range form 30 to 250 cm
            this.height = height;
        else this.height = 165; // average Thai height
        if (weight >= 0.5 && weight <= 600) // Thai range form 0.5 to 600 kg
            this.weight = weight;
        else this.weight = 60; // average Thai weight
        if (bloodGroup != null && (
            bloodGroup.equalsIgnoreCase("A") ||
            bloodGroup.equalsIgnoreCase("B") ||
            bloodGroup.equalsIgnoreCase("AB") ||
            bloodGroup.equalsIgnoreCase("O") ||
            bloodGroup.equalsIgnoreCase("A+") ||
            bloodGroup.equalsIgnoreCase("B+") ||
            bloodGroup.equalsIgnoreCase("AB+") ||
            bloodGroup.equalsIgnoreCase("O+") ||
            bloodGroup.equalsIgnoreCase("A-") ||
            bloodGroup.equalsIgnoreCase("B-") ||
            bloodGroup.equalsIgnoreCase("AB-") ||
            bloodGroup.equalsIgnoreCase("O-"))) { // Blood types from O to AB
            this.bloodGroup = bloodGroup.toUpperCase();
        } else this.bloodGroup = "O+"; // average Thai blood type
        if (phoneNumber != null) {
            String clearLine = phoneNumber.replaceAll("[\\s-]","");
            if (clearLine.matches("\\d{10}"))
                this.phoneNumber = phoneNumber;
            else this.phoneNumber = "000-000-0000";
        } else this.phoneNumber = "000-000-0000"; // set default phone number to 000-000-0000
    }

    public Patient(){
        // if nothing is provided, id is 999, name is unknown, birth is 2026, use default height and weight
        this(999, "Unknown", 2026, 999, 999, "O+", "000-000-0000");
    }

    public int getId() {return this.id;}
    public String getName() {return this.name;}
    public int getBirthYear() {return this.birthYear;}
    public double getHeight() {return this.height;}
    public double getWeight() {return this.weight;}
    public String getBloodGroup() {return this.bloodGroup;}
    public String getPhoneNumber() {return this.phoneNumber;}


    public int getAge(int currentYear){
        // Need to verify currentYear
        if (currentYear > 0 && currentYear > birthYear) // assuming that this person isn't born in the future
            return currentYear - birthYear;
        return -1; // id marked -1 for later inspection
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight;
    }

    public double getBMI() {
        if (this.height <= 0 || this.weight <= 0) return 0.0;
        double heightMeter = this.height / 100.0; // cm to m
        return this.weight / (heightMeter * heightMeter);
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        // Valid Phone creation
        try {
            Phone phone1 = new Phone("iPhone 15", "1234567890123456");
        } catch (ValidationException e) {
            System.err.println("Error creating phone1: " + e.getMessage());
        }

        // Invalid Phone creation: Empty name
        try {
            Phone phone2 = new Phone("", "9876543210987654");
        } catch (ValidationException e) {
            System.err.println("Error creating phone2: " + e.getMessage());
        }

        // Invalid Phone creation: Empty serial number
        try {
            Phone phone3 = new Phone("Samsung Galaxy", "");
        } catch (ValidationException e) {
            System.err.println("Error creating phone3: " + e.getMessage());
        }

        // Invalid Phone creation: Incorrect serial number length
        try {
            Phone phone4 = new Phone("Google Pixel", "12345");
        } catch (ValidationException e) {
            System.err.println("Error creating phone4: " + e.getMessage());
        }

        // Invalid Phone creation: Null values
        try {
            Phone phone5 = new Phone(null, "1234567890123456");
        } catch (ValidationException e) {
            System.err.println("Error creating phone5: " + e.getMessage());
        }
    }
}
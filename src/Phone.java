public class Phone {
    private String name;
    private String serialNumber;

    public Phone(String name, String serialNumber) throws ValidationException{
       if (name == null || name.trim().isEmpty()){
           throw new ValidationException("Phone name cannot be empty");
       }
       if (serialNumber == null || serialNumber.trim().isEmpty()){
           throw new ValidationException("Serial number cannot be empty");
       }
       if (serialNumber.length() != 16){
           throw new ValidationException("Serial number must be exactly 16 digits long.");
       }

        this.name = name;
        this.serialNumber = serialNumber;
        System.out.println("Phone created: " + name + " with serial number " + serialNumber);

    }

    public String getName() {
        return name;
    }

    public String getSerialNumber() {
        return serialNumber;
    }
}


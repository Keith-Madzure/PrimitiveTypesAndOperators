public class Marsweight {
    public static void main(String[] args) {

        float earthWeightKeith = 62.5f;        // Initial weight on Earth in kg
        float marsGravityPercentKeith = 0.38f;  // Mars gravity is 38% of Earth's

        // Calculating weight on Mars (stored as float)
        float marsWeightFloatKeith = earthWeightKeith * marsGravityPercentKeith;
        System.out.println("1. Weight on Mars (float): " + marsWeightFloatKeith + " kg");

        // Assigning result to a new double variable
        double marsWeightDoubleKeith = marsWeightFloatKeith;
        System.out.println("2. Weight on Mars converted to double: " + marsWeightDoubleKeith + " kg");

        // Printing double variable with 4 decimal places
        System.out.printf("3. Weight on Mars with 4 decimal places: %.4f kg%n", marsWeightDoubleKeith);

        // Cast double to int (truncates decimal part)
        int marsWeightIntKeith = (int) marsWeightDoubleKeith;
        System.out.println("4. Weight on Mars cast to int (truncated): " + marsWeightIntKeith + " kg");

        // Cast int to char (converts number to ASCII character)
        char marsWeightCharKeith = (char) marsWeightIntKeith;
        System.out.println("5. Weight on Mars cast to char (ASCII character): '" + marsWeightCharKeith + "' (ASCII value: " + (int)marsWeightCharKeith + ")");

        // Perform math operation on char and assign to new int
        // Adding 10 to the ASCII value
        int mathOperationResultKeith = marsWeightCharKeith + 10;
        System.out.println("6. After adding 10 to the char value: " + mathOperationResultKeith + " (ASCII value + 10)");
    }
}
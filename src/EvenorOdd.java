public class EvenorOdd {
    public static void main(String[] args) {
        // Generate random number between 1 and 100 using Math.random()
        // Math.random() returns 0.0 to 0.999, multiply by 100 gives 0-99, add 1 gives 1-100
        int randomNumberKeith = (int) (Math.random() * 100) + 1;
        System.out.println("1. Generated random number: " + randomNumberKeith);

        // Check if number is even or odd using modulo operator (%)
        // If number % 2 == 0, it's even (divisible by 2), otherwise it's odd
        if (randomNumberKeith % 2 == 0) {
            System.out.println("2. The number " + randomNumberKeith + " is EVEN (divisible by 2)");
        } else {
            System.out.println("2. The number " + randomNumberKeith + " is ODD (not divisible by 2)");
        }

    }
}

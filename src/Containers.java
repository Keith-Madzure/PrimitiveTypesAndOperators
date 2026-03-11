public class Containers {
    public static void main(String[] args) {
        // Choose odd number between 50-100 for total bricks
        int amountOfBricks = 73;  // Odd number
        System.out.println("1. Total number of Lego bricks: " + amountOfBricks);

        // Choose even number between 5-10 for container capacity
        int containerCapacity = 8;
        System.out.println("2. Container capacity (bricks per container): " + containerCapacity);

        // Calculate number of full containers (integer division)
        int fullContainers = amountOfBricks / containerCapacity;
        System.out.println("3. Number of FULL containers: " + fullContainers);

        // Calculate total containers needed (full + partial)
        // Ceiling division: (total + capacity - 1) / capacity ensures rounding up
        int totalContainers = (amountOfBricks + containerCapacity - 1) / containerCapacity;
        System.out.println("4. Total containers needed (full + partial): " + totalContainers);

        // Calculate remaining bricks in the last container using modulo
        int remainingBricks = amountOfBricks % containerCapacity;
        System.out.println("5. Bricks in the last (not full) container: " + remainingBricks);

        // Alternative calculation for partial container
        if (remainingBricks > 0) {
            System.out.println("6. The last container is " + remainingBricks + "/" + containerCapacity + " full");
        } else {
            System.out.println("6. All containers are perfectly full!");
        }

        // Verification
        System.out.println("\n--- Verification ---");
        System.out.println("Total bricks: " + amountOfBricks);
        System.out.println("Bricks in full containers: " + (fullContainers * containerCapacity));
        System.out.println("Bricks in last container: " + remainingBricks);
        System.out.println("Sum: " + (fullContainers * containerCapacity + remainingBricks));
    }
}

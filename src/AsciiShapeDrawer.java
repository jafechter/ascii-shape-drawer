import java.util.Scanner;

public class AsciiShapeDrawer {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean repeat = true;

        while (repeat) {
            // Get shape input
            String shape = getShapeInput(scanner);

            // Get height input
            int height = getHeightInput(scanner);

            // Get optional label
            String label = getOptionalString(scanner, "Enter a label (press Enter for default 'LU'):", "LU");

            // Get optional label row
            int labelRow = getOptionalInt(scanner, "Enter the row to place label (press Enter for default row 4):", 4);

            // Draw the shape
            switch (shape.toLowerCase()) {
                case "triangle":
                    drawTriangle(height, label, labelRow);
                    break;
                case "square":
                    drawSquare(height, label, labelRow);
                    break;
                case "diamond":
                    drawDiamond(height, label, labelRow);
                    break;
            }

            // Ask to repeat
            System.out.print("\nWould you like to draw another shape? (yes/no): ");
            String again = scanner.nextLine().trim().toLowerCase();
            repeat = again.equals("yes") || again.equals("y");
        }

        System.out.println("Goodbye!");
        scanner.close();
    }

    private static String getShapeInput(Scanner scanner) {
        while (true) {
            System.out.print("Which shape would you like to draw? (triangle/square/diamond): ");
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("triangle") || input.equals("square") || input.equals("diamond")) {
                return input;
            }
            System.out.println("Invalid shape. Please try again.");
        }
    }

    private static int getHeightInput(Scanner scanner) {
        while (true) {
            System.out.print("Enter the height of the shape (positive integer): ");
            String input = scanner.nextLine().trim();
            try {
                int height = Integer.parseInt(input);
                if (height > 0) {
                    return height;
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("Invalid height. Please enter a positive integer.");
        }
    }

    private static String getOptionalString(Scanner scanner, String prompt, String defaultVal) {
        System.out.print(prompt);
        String input = scanner.nextLine();
        return input.isEmpty() ? defaultVal : input;
    }

    private static int getOptionalInt(Scanner scanner, String prompt, int defaultVal) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        try {
            int value = Integer.parseInt(input);
            return value;
        } catch (NumberFormatException e) {
            return defaultVal;
        }
    }

    private static void drawTriangle(int height, String label, int labelRow) {
        System.out.println("\n--- Drawing Triangle ---");
        for (int i = 1; i <= height; i++) {
            int numStars = 2 * i - 1;
            String spaces = " ".repeat(height - i);
            String stars = "*".repeat(numStars);

            if (i == labelRow) {
                stars = insertLabel(stars, label);  // Insert into stars only
            }

            System.out.println(spaces + stars);
        }
    }

    private static void drawSquare(int height, String label, int labelRow) {
        System.out.println("\n--- Drawing Square ---");
        for (int i = 1; i <= height; i++) {
            String line = "*".repeat(height);
            if (i == labelRow) {
                line = insertLabel(line, label);
            }
            System.out.println(line);
        }
    }

    private static void drawDiamond(int height, String label, int labelRow) {
        System.out.println("\n--- Drawing Diamond ---");

        if (height % 2 == 0) height++; // Ensure height is odd
        int mid = height / 2 + 1;

        for (int i = 1; i <= height; i++) {
            int stars = i <= mid ? 2 * i - 1 : 2 * (height - i) + 1;
            int spaces = (height - stars) / 2;

            String padding = " ".repeat(spaces);
            String starLine = "*".repeat(stars);

            if (i == labelRow) {
                starLine = insertLabel(starLine, label); // Label inserted only into stars
            }

            System.out.println(padding + starLine);
        }
    }

    private static String insertLabel(String line, String label) {
        int start = (line.length() - label.length()) / 2;
        if (start < 0) return label;
        return line.substring(0, start) + label + line.substring(start + label.length());
    }
}
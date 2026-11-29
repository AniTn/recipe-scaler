import java.util.Scanner;

public class RecipeConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get user inputs of recipe, original, and desired
        System.out.println("Enter original recipe text split with // :");
        String recipeInput = scanner.nextLine();

        System.out.println("Enter Original Serving Size (enter a number):");
        double originalServings = scanner.nextDouble();

        System.out.println("Enter Desired Serving Size (enter a number):");
        double desiredServings = scanner.nextDouble();

        // Calculate scale factor
            //Get scale
        double scaleFactor = desiredServings / originalServings;
            // Split recipe into their measurements + unit + ingredient and store into an array
        String[] ingredients = recipeInput.split("//");

        //Outputting Rescaled Recipe
        System.out.printf("\n--- Rescaled Recipe (Scaled to %.2f) ---\n", scaleFactor);
            // Process each ingredient
        for (int i = 0; i < ingredients.length ; i++) {
            String item = ingredients[i];
            item = item.trim(); //incase user adds space

            // Split into 2 pieces: [0] amount, [1] unit + ingredient name
            String[] parts = item.split(" ", 2);

            //Check if user formatted input recipe correctly
            if (parts.length < 2) {
                System.out.println("Please format as \"# unit\"");
                continue;
            }
            try {
                double amount = parseAmount(parts[0]);
                double scaledAmount = amount * scaleFactor;
                System.out.println("- " + fractionFormat(scaledAmount) + " " + parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("Please format as \"# unit//\"");
            }
        }
        scanner.close();
    }

    // Helper method to handle whole numbers, decimals, and fractions
    private static double parseAmount(String amountStr) {
        if (amountStr.contains("/")) {
            String[] fraction = amountStr.split("/");
            double numerator = Double.parseDouble(fraction[0]);
            double denominator = Double.parseDouble(fraction[1]);
            return numerator / denominator;
        }
        return Double.parseDouble(amountStr);
    }

    // Convert decimals to fractions (nearest 1/8)
    private static String fractionFormat(double amount) {
        int eighths = (int) Math.round(amount * 8);
        int whole = eighths / 8;
        int remainder = eighths % 8;

        // If remainder = 0 --> return the whole number
        if (remainder == 0) {
            return String.valueOf(whole);
        }

        // Match the remaining eighths to a simplified cooking fraction
        String fraction = "";
        if (remainder == 1) {
            fraction = "1/8";
        } else if (remainder == 2) {
            fraction = "1/4";
        } else if (remainder == 3) {
            fraction = "3/8";
        } else if (remainder == 4) {
            fraction = "1/2";
        } else if (remainder == 5) {
            fraction = "5/8";
        } else if (remainder == 6) {
            fraction = "3/4";
        } else if (remainder == 7) {
            fraction = "7/8";
        }

        // Return just the fraction if whole is 0
        if (whole == 0) {
            return fraction;
        }
        return whole + " " + fraction;
    }
}

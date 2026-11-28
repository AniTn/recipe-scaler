import java.util.Scanner;

public class RecipeConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get user input
        System.out.println("Enter original recipe text:");
        String recipeInput = scanner.nextLine();

        System.out.println("Enter Original Serving Size:");
        double originalServings = scanner.nextDouble();

        System.out.println("Enter Desired Serving Size:");
        double desiredServings = scanner.nextDouble();

        // Calculate scale factor
            //Get ratio
        double scaleFactor = desiredServings / originalServings;
            // Split recipe and store into array
        String[] ingredients = recipeInput.split("//");

        //Outputting Rescaled Recipe
        System.out.printf("\n--- Rescaled Recipe (Scaled to %.2f) ---\n", scaleFactor);
            // Process each ingredient
        for (int i = 0; i < ingredients.length ; i++) {
            String item = ingredients[i];
            item = item.trim(); //incase user adds space

            // Split into 2 pieces: [0] amount, [1] unit + ingredient name
            String[] parts = item.split(" ", 2);

            //Check if user formatted correctly
            if (parts.length < 2) {
                System.out.println("Please format as \"# unit\"");
                continue;
            }


            try {
                double amount = parseAmount(parts[0]);
                double scaledAmount = amount * scaleFactor;
                System.out.println("- " + scaledAmount + " " + parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("Please format as \"# unit\"");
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

    //convert decimals to fractions if possible
}

import java.util.Scanner;

public class Canteen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalQuantity = 0;
        double totalBeforeDeductions = 0.0;
        double totalDeductions = 0.0;
        
        boolean ordering = true;

        while (ordering) {
            System.out.println("===== M E N U =====");
            System.out.println("1. Burger   - $80.00");
            System.out.println("2. Pizza    - $120.00");
            System.out.println("3. Pasta    - $100.00");
            System.out.println("4. Sandwich - $70.00");
            System.out.println("5. Milk Tea - $90.00\n");

            
            System.out.print("Enter item number: ");
            int item = scanner.nextInt();
            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();

            
            if (item < 1 || item > 5 || quantity < 1 || quantity > 10) {
                System.out.println("\nInvalid order! Please enter a valid item and quantity.\n");
                continue; // Restart the loop prompt
            }

            
            double price = 0.0;
            if (item == 1) {
                price = 80.00;
            } else if (item == 2) {
                price = 120.00;
            } else if (item == 3) {
                price = 100.00;
            } else if (item == 4) {
                price = 70.00;
            } else if (item == 5) {
                price = 90.00;
            }

            
            System.out.print("Are you a student? (Y/N): ");
            char isStudent = scanner.next().toUpperCase().charAt(0);

            
            double subtotal = price * quantity;
            double discount = 0.0;

            if (isStudent == 'Y') {
                discount = subtotal * 0.10; 
            }

            double orderTotal = subtotal - discount;

            
            System.out.printf("%nSubtotal: $%.2f%n", subtotal);
            System.out.printf("Discount: $%.2f%n", discount);
            System.out.printf("Order total: $%.2f%n%n", orderTotal);

            
            totalQuantity += quantity;
            totalBeforeDeductions += subtotal;
            totalDeductions += discount;

           
            System.out.print("Do you want to order again? (Y/N): ");
            char choice = scanner.next().toUpperCase().charAt(0);
            if (choice == 'N') {
                ordering = false;
            }
            System.out.println();
        }

        
        double finalAmount = totalBeforeDeductions - totalDeductions;
        System.out.println("Total quantity of items purchased: " + totalQuantity);
        System.out.printf("Total amount before deductions: $%.2f%n", totalBeforeDeductions);
        System.out.printf("Total deduction: $%.2f%n", totalDeductions);
        System.out.printf("Final amount to pay: $%.2f%n", finalAmount);

        scanner.close();
    }
}
package CC3;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Your Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Your Money: ");
        double money = scanner.nextInt();
        if (money < 0){
            throw new InputMismatchException("What the heck is negative money");
        }

        Customer customer = new Customer(name, money);
        ShoppingCart shoppingCart = new ShoppingCart(customer);

        String foodChoice;
        double foodPrice;
        double choice;

        do {
            System.out.print(shoppingCart.getMenu());
            choice = scanner.nextInt();
            scanner.nextLine();
            if (choice == 1){
                System.out.print(shoppingCart.getFoodMenu());
                int isChoice = scanner.nextInt();
                switch (isChoice) {
                    case 1:
                        foodChoice = "ADOBO";
                        foodPrice = 60;
                        break;
                    case 2:
                        foodChoice = "SINIGANG";
                        foodPrice = 65;
                        break;
                    case 3:
                        foodChoice = "KARE-KARE";
                        foodPrice = 75;
                        break;
                    case 4:
                        foodChoice = "FRIED CHICKEN";
                        foodPrice = 60;
                        break;
                    default:
                        System.out.println("Invalid choice!");
                        return;
                }
                Product product = new Product(foodChoice, foodPrice);
                shoppingCart.addProduct(product);
            } else if (choice == 2) {
                shoppingCart.viewCart();
            } else if (choice == 3) {
                double total = shoppingCart.calculateTotal();
                double discount = shoppingCart.totalDiscount();
                System.out.println("Total to pay: ₱" + total);
                System.out.println("Discounted: " + discount);

                if (customer.processPayment(discount)) {
                    System.out.println("Payment successful!");
                    System.out.println("Remaining money: " + customer.getMoney());
                } else {
                    System.out.println("Not enough money.");
                }
            } else if (choice == 4) {
                System.out.println("Thank You For Shopping ma prend");
            } else {
                System.out.println("Wrong Choice Ma Prend ");
            }
        } while (choice != 4);
    }
}

package CC3;
import java.util.ArrayList;
import java.util.List;
public class ShoppingCart {

    List<Product> products;
    Customer customer;
    String menu;
    double totalPrice;
    double totalDiscount;
    String foodMenu;

    //Constructor
    public ShoppingCart(Customer customer){
        this.customer = customer;
        this.products = new ArrayList<>();
        this.totalPrice = 0;
        this.menu = """
                SHOPPING MENU:
                1. View Product
                2. View Cart
                3. Checkout
                4. Exit
               
                Enter your choice:  """;
        this.foodMenu = """
                FOOD MENU:
                1. ADOBO - 60₱
                2. SINIGANG - 65₱
                3. KARE-KARE - 75₱
                4. FRIEND CHICKEN - 60₱
                
                Enter Choice: """;
    }



    public String getFoodMenu(){
        return foodMenu;
    }

    public void addProduct(Product p){
        products.add(p);
    }

    public double calculateTotal(){
        double sum = 0;
        for (Product p : products) {
            sum += p.getPrice();

        }
        return sum;
    }

    public double totalDiscount(){
        double discountedTotal = 0;
        for (Product product : products){
            discountedTotal += product.getApplyDiscountPrice();

        }
        return totalDiscount;
    }

    public String getMenu(){
        return menu;
    }

    public void viewCart(){
        if (products.isEmpty()){
            System.out.println("CART IS EMPTY");
            return;
        }

        System.out.println("CART");
        for (Product p : products) {
            System.out.println("- " + p.getNameOfFood() + " : " + p.getPrice());
        }
        System.out.println("Total: " + calculateTotal());
    }
}
